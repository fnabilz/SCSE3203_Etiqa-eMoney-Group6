package Group6.Etiqa_eMoney.Service;

import Group6.Etiqa_eMoney.Domain.Finance.*;
import Group6.Etiqa_eMoney.Repository.FinanceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/** Business rules for UC007 (validate), UC008 (batch) and UC009 (logs). */
@Service
public class FinanceService {

    public static final BigDecimal MAX_PAYOUT = new BigDecimal("5000.00");

    private final FinanceRepository repo;

    public FinanceService(FinanceRepository repo) {
        this.repo = repo;
    }

    // ================= UC007 - Validate Payout Request =================
    public synchronized List<PayoutRequest> getRequests(String status) {
        List<PayoutRequest> out = new ArrayList<>();
        for (PayoutRequest r : repo.findAllRequests()) {
            if (status == null || status.isBlank() || r.getStatus().name().equals(status)) out.add(r);
        }
        return out;
    }

    public synchronized PayoutRequest findRequest(String id) {
        return repo.findRequestById(id).orElse(null);
    }

    public synchronized Map<String, Long> requestCounts() {
        Map<String, Long> counts = new LinkedHashMap<>();
        for (PayoutStatus s : List.of(PayoutStatus.PENDING, PayoutStatus.VALIDATED, PayoutStatus.REJECTED)) {
            counts.put(s.name(), repo.findAllRequests().stream().filter(r -> r.getStatus() == s).count());
        }
        return counts;
    }

    /** Checks shown to the officer. Key = check name, value = passed. */
    public synchronized Map<String, Boolean> runChecks(PayoutRequest r) {
        Map<String, Boolean> checks = new LinkedHashMap<>();
        boolean walletOk = repo.findWalletById(r.getWalletId()).map(Wallet::isActive).orElse(false);
        checks.put("Wallet exists and is active", walletOk);
        checks.put("Amount is between RM0.01 and RM5,000.00",
                r.getAmount().signum() > 0 && r.getAmount().compareTo(MAX_PAYOUT) <= 0);
        boolean duplicate = repo.findAllRequests().stream().anyMatch(o ->
                o.getId().compareTo(r.getId()) < 0
                        && o.getStatus() != PayoutStatus.REJECTED
                        && o.getWalletId().equals(r.getWalletId())
                        && o.getType() == r.getType()
                        && o.getAmount().compareTo(r.getAmount()) == 0);
        checks.put("Not a duplicate of an earlier request", !duplicate);
        return checks;
    }

    public boolean allPassed(PayoutRequest r) {
        return !runChecks(r).containsValue(false);
    }

    /** Returns an error message, or null when the request was validated. */
    public synchronized String validate(String id, String officer) {
        PayoutRequest r = findRequest(id);
        if (r == null) return "Payout request not found.";
        if (r.getStatus() != PayoutStatus.PENDING) return "Only pending requests can be validated.";
        if (!allPassed(r)) return "This request failed one or more checks. Reject it with a reason.";
        r.setStatus(PayoutStatus.VALIDATED);
        log(LocalDateTime.now(), r, null, LogAction.VALIDATED, officer, "All validation checks passed");
        return null;
    }

    public synchronized String reject(String id, String reason, String officer) {
        PayoutRequest r = findRequest(id);
        if (r == null) return "Payout request not found.";
        if (r.getStatus() != PayoutStatus.PENDING) return "Only pending requests can be rejected.";
        if (reason == null || reason.isBlank()) return "Enter a reason before rejecting.";
        r.setStatus(PayoutStatus.REJECTED);
        r.setRejectReason(reason.trim());
        log(LocalDateTime.now(), r, null, LogAction.REJECTED, officer, reason.trim());
        return null;
    }

    // ================= UC008 - Process Payout Batch =================
    public synchronized List<PayoutRequest> readyForBatch() {
        List<PayoutRequest> out = new ArrayList<>();
        for (PayoutRequest r : repo.findAllRequests()) if (r.getStatus() == PayoutStatus.VALIDATED) out.add(r);
        return out;
    }

    public synchronized List<PayoutBatch> getBatches() {
        List<PayoutBatch> out = repo.findAllBatches();
        Collections.reverse(out);
        return out;
    }

    public synchronized String createBatch(List<String> ids, LocalDateTime scheduledAt, String officer) {
        if (ids == null || ids.isEmpty()) return "Select at least one validated payout.";
        if (scheduledAt == null || scheduledAt.isBefore(LocalDateTime.now()))
            return "Choose a scheduled time in the future.";
        List<PayoutRequest> chosen = new ArrayList<>();
        for (String id : ids) {
            PayoutRequest r = findRequest(id);
            if (r != null && r.getStatus() == PayoutStatus.VALIDATED) chosen.add(r);
        }
        if (chosen.isEmpty()) return "None of the selected payouts are ready for batching.";

        String batchId = repo.nextBatchId();
        BigDecimal total = BigDecimal.ZERO;
        List<String> payoutIds = new ArrayList<>();
        for (PayoutRequest r : chosen) {
            total = total.add(r.getAmount());
            payoutIds.add(r.getId());
            r.setStatus(PayoutStatus.BATCHED);
            r.setBatchId(batchId);
            log(LocalDateTime.now(), r, batchId, LogAction.BATCHED, officer, "Added to batch " + batchId);
        }
        repo.saveBatch(new PayoutBatch(batchId, LocalDateTime.now(), scheduledAt, payoutIds, total, BatchStatus.SCHEDULED));
        return null;
    }

    /** Stands in for the scheduled run: credits each wallet in the batch. */
    public synchronized String processBatch(String batchId, String officer) {
        PayoutBatch b = repo.findBatchById(batchId).orElse(null);
        if (b == null) return "Batch not found.";
        if (b.getStatus() != BatchStatus.SCHEDULED) return "Only scheduled batches can be processed.";
        int ok = 0, failed = 0;
        for (String pid : b.getPayoutIds()) {
            PayoutRequest r = findRequest(pid);
            Wallet w = repo.findWalletById(r.getWalletId()).orElse(null);
            if (w != null && w.isActive()) {
                w.credit(r.getAmount());
                r.setStatus(PayoutStatus.CREDITED);
                log(LocalDateTime.now(), r, batchId, LogAction.CREDITED, "System", "Credited to wallet " + r.getWalletId());
                ok++;
            } else {
                r.setStatus(PayoutStatus.FAILED);
                log(LocalDateTime.now(), r, batchId, LogAction.FAILED, "System", "Wallet " + r.getWalletId() + " is not active");
                failed++;
            }
        }
        b.setStatus(failed == 0 ? BatchStatus.COMPLETED : (ok == 0 ? BatchStatus.FAILED : BatchStatus.PARTIALLY_FAILED));
        return null;
    }

    public synchronized String cancelBatch(String batchId, String officer) {
        PayoutBatch b = repo.findBatchById(batchId).orElse(null);
        if (b == null) return "Batch not found.";
        if (b.getStatus() != BatchStatus.SCHEDULED) return "Only scheduled batches can be cancelled.";
        for (String pid : b.getPayoutIds()) {
            PayoutRequest r = findRequest(pid);
            r.setStatus(PayoutStatus.VALIDATED);
            r.setBatchId(null);
            log(LocalDateTime.now(), r, batchId, LogAction.BATCH_CANCELLED, officer,
                    "Batch " + batchId + " cancelled, payout returned to validated");
        }
        b.setStatus(BatchStatus.CANCELLED);
        return null;
    }

    // ================= UC009 - View and Search Finance Logs =================
    public synchronized List<FinanceLog> searchLogs(String q, String type, String action,
                                                    LocalDate from, LocalDate to, String batchId) {
        String needle = q == null ? "" : q.trim().toLowerCase();
        List<FinanceLog> out = new ArrayList<>();
        for (FinanceLog l : repo.findAllLogs()) {
            if (!needle.isEmpty() && !(l.getPayoutId().toLowerCase().contains(needle)
                    || l.getWalletId().toLowerCase().contains(needle)
                    || l.getPolicyholder().toLowerCase().contains(needle))) continue;
            if (type != null && !type.isBlank() && !l.getType().name().equals(type)) continue;
            if (action != null && !action.isBlank() && !l.getAction().name().equals(action)) continue;
            if (batchId != null && !batchId.isBlank()
                    && !batchId.trim().equalsIgnoreCase(l.getBatchId() == null ? "" : l.getBatchId())) continue;
            if (from != null && l.getTimestamp().toLocalDate().isBefore(from)) continue;
            if (to != null && l.getTimestamp().toLocalDate().isAfter(to)) continue;
            out.add(l);
        }
        out.sort(Comparator.comparing(FinanceLog::getTimestamp).reversed());
        return out;
    }

    public synchronized List<FinanceLog> historyOf(String payoutId) {
        List<FinanceLog> out = new ArrayList<>();
        for (FinanceLog l : repo.findAllLogs()) if (l.getPayoutId().equals(payoutId)) out.add(l);
        out.sort(Comparator.comparing(FinanceLog::getTimestamp));
        return out;
    }

    private void log(LocalDateTime time, PayoutRequest r, String batchId, LogAction action,
                     String by, String remark) {
        repo.saveLog(new FinanceLog(repo.nextLogId(), time, r.getId(), batchId, r.getWalletId(),
                r.getPolicyholder(), r.getType(), action, by, remark));
    }
}