package Group6.Etiqa_eMoney.Repository;

import Group6.Etiqa_eMoney.Domain.Finance.*;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/** Keeps all finance data in memory. Data resets when the application restarts. */
@Repository
public class InMemoryFinanceRepository implements FinanceRepository {

    private final List<PayoutRequest> requests = new ArrayList<>();
    private final List<PayoutBatch> batches = new ArrayList<>();
    private final List<FinanceLog> logs = new ArrayList<>();
    private final Map<String, Wallet> wallets = new HashMap<>();
    private int logCounter = 0;
    private int batchCounter = 0;

    public InMemoryFinanceRepository() {
        seed();
    }

    @Override public List<PayoutRequest> findAllRequests() { return new ArrayList<>(requests); }

    @Override public Optional<PayoutRequest> findRequestById(String id) {
        return requests.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    @Override public List<PayoutBatch> findAllBatches() { return new ArrayList<>(batches); }

    @Override public Optional<PayoutBatch> findBatchById(String id) {
        return batches.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    @Override public void saveBatch(PayoutBatch batch) { batches.add(batch); }

    @Override public String nextBatchId() { return String.format("BT-%03d", ++batchCounter); }

    @Override public List<FinanceLog> findAllLogs() { return new ArrayList<>(logs); }

    @Override public void saveLog(FinanceLog log) { logs.add(log); }

    @Override public String nextLogId() { return String.format("LG-%04d", ++logCounter); }

    @Override public Optional<Wallet> findWalletById(String walletId) {
        return Optional.ofNullable(wallets.get(walletId));
    }

    // ---------- sample data ----------
    private void seed() {
        String[][] w = {
            {"W-2001", "true", "120.00"}, {"W-2002", "true", "15.50"}, {"W-2003", "true", "0.00"},
            {"W-2004", "false", "0.00"},  {"W-2005", "true", "42.00"}, {"W-2006", "true", "310.75"},
            {"W-2007", "true", "88.00"},  {"W-2008", "true", "5.00"},  {"W-2010", "true", "200.00"}
        };
        for (String[] x : w) wallets.put(x[0], new Wallet(x[0], Boolean.parseBoolean(x[1]), new BigDecimal(x[2])));

        LocalDate today = LocalDate.now();
        add("PR-1001", "Aina Sofea", "W-2001", PayoutType.SURPLUS, "450.00", today.minusDays(2), PayoutStatus.PENDING);
        add("PR-1002", "Muhammad Haziq", "W-2002", PayoutType.CASHBACK, "38.50", today.minusDays(2), PayoutStatus.PENDING);
        add("PR-1003", "Nur Aliya", "W-2003", PayoutType.SURPLUS, "1200.00", today.minusDays(1), PayoutStatus.PENDING);
        add("PR-1004", "Tan Wei Ming", "W-2004", PayoutType.CASHBACK, "75.00", today.minusDays(1), PayoutStatus.PENDING);
        add("PR-1005", "Siti Hajar", "W-2005", PayoutType.SURPLUS, "0.00", today.minusDays(1), PayoutStatus.PENDING);
        add("PR-1006", "Kumar Raj", "W-2006", PayoutType.CASHBACK, "52.00", today.minusDays(4), PayoutStatus.VALIDATED);
        add("PR-1007", "Farah Nadia", "W-2007", PayoutType.SURPLUS, "800.00", today.minusDays(4), PayoutStatus.VALIDATED);
        add("PR-1008", "Lim Hui Ying", "W-2008", PayoutType.CASHBACK, "20.00", today.minusDays(5), PayoutStatus.REJECTED);
        add("PR-1009", "Aina Sofea", "W-2001", PayoutType.SURPLUS, "450.00", today, PayoutStatus.PENDING);
        add("PR-1010", "Hafiz Rahman", "W-2010", PayoutType.CASHBACK, "64.20", today.minusDays(7), PayoutStatus.CREDITED);

        LocalDateTime now = LocalDateTime.now();
        for (PayoutRequest r : requests) {
            LocalDateTime t = r.getRequestedDate().atTime(9, 15);
            log(t, r, null, LogAction.REQUESTED, "System", "Payout request received");
            if (r.getStatus() == PayoutStatus.VALIDATED || r.getStatus() == PayoutStatus.CREDITED) {
                log(t.plusHours(2), r, null, LogAction.VALIDATED, "Finance Officer", "All validation checks passed");
            }
        }

        PayoutRequest rejected = findRequestById("PR-1008").orElseThrow();
        rejected.setRejectReason("Wallet details do not match the policy record");
        log(now.minusDays(5).withHour(11).withMinute(30), rejected, null, LogAction.REJECTED,
                "Finance Officer", rejected.getRejectReason());

        PayoutRequest credited = findRequestById("PR-1010").orElseThrow();
        credited.setBatchId("BT-001");
        batchCounter = 1;
        batches.add(new PayoutBatch("BT-001", now.minusDays(6), now.minusDays(6).withHour(18).withMinute(0),
                new ArrayList<>(List.of("PR-1010")), credited.getAmount(), BatchStatus.COMPLETED));
        log(now.minusDays(6).withHour(10).withMinute(0), credited, "BT-001", LogAction.BATCHED,
                "Finance Officer", "Added to batch BT-001");
        log(now.minusDays(6).withHour(18).withMinute(0), credited, "BT-001", LogAction.CREDITED,
                "System", "Credited to wallet W-2010");
    }

    private void add(String id, String name, String wallet, PayoutType type, String amount,
                     LocalDate date, PayoutStatus status) {
        requests.add(new PayoutRequest(id, name, wallet, type, new BigDecimal(amount), date, status));
    }

    private void log(LocalDateTime time, PayoutRequest r, String batchId, LogAction action,
                     String by, String remark) {
        logs.add(new FinanceLog(nextLogId(), time, r.getId(), batchId, r.getWalletId(),
                r.getPolicyholder(), r.getType(), action, by, remark));
    }
}
