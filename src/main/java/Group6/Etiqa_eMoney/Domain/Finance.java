package Group6.Etiqa_eMoney.Domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * All finance domain types in one file: enums first, then the data classes.
 * Use them as Finance.PayoutRequest, Finance.PayoutStatus, and so on
 * (or import Group6.Etiqa_eMoney.Domain.Finance.* to use the short names).
 */
public final class Finance {

    private Finance() { }

    public enum PayoutType {
        SURPLUS("Surplus"),
        CASHBACK("Cashback");

        private final String label;

        PayoutType(String label) { this.label = label; }

        public String getLabel() { return label; }
    }

    public enum PayoutStatus {
        PENDING("Pending"),
        VALIDATED("Validated"),
        REJECTED("Rejected"),
        BATCHED("Batched"),
        CREDITED("Credited"),
        FAILED("Failed");

        private final String label;

        PayoutStatus(String label) { this.label = label; }

        public String getLabel() { return label; }
    }

    public enum BatchStatus {
        SCHEDULED("Scheduled"),
        COMPLETED("Completed"),
        PARTIALLY_FAILED("Partially failed"),
        FAILED("Failed"),
        CANCELLED("Cancelled");

        private final String label;

        BatchStatus(String label) { this.label = label; }

        public String getLabel() { return label; }
    }

    public enum LogAction {
        REQUESTED("Requested"),
        VALIDATED("Validated"),
        REJECTED("Rejected"),
        BATCHED("Batched"),
        CREDITED("Credited"),
        FAILED("Failed"),
        BATCH_CANCELLED("Batch cancelled");

        private final String label;

        LogAction(String label) { this.label = label; }

        public String getLabel() { return label; }
    }

    public static class Wallet {
        private final String walletId;
        private boolean active;
        private BigDecimal balance;

        public Wallet(String walletId, boolean active, BigDecimal balance) {
            this.walletId = walletId;
            this.active = active;
            this.balance = balance;
        }

        public String getWalletId() { return walletId; }
        public boolean isActive() { return active; }
        public void setActive(boolean active) { this.active = active; }
        public BigDecimal getBalance() { return balance; }
        public void credit(BigDecimal amount) { this.balance = this.balance.add(amount); }
    }

    public static class PayoutRequest {
        private final String id;
        private final String policyholder;
        private final String walletId;
        private final PayoutType type;
        private final BigDecimal amount;
        private final LocalDate requestedDate;
        private PayoutStatus status;
        private String rejectReason;
        private String batchId;

        public PayoutRequest(String id, String policyholder, String walletId, PayoutType type,
                             BigDecimal amount, LocalDate requestedDate, PayoutStatus status) {
            this.id = id;
            this.policyholder = policyholder;
            this.walletId = walletId;
            this.type = type;
            this.amount = amount;
            this.requestedDate = requestedDate;
            this.status = status;
        }

        public String getId() { return id; }
        public String getPolicyholder() { return policyholder; }
        public String getWalletId() { return walletId; }
        public PayoutType getType() { return type; }
        public BigDecimal getAmount() { return amount; }
        public LocalDate getRequestedDate() { return requestedDate; }
        public PayoutStatus getStatus() { return status; }
        public void setStatus(PayoutStatus status) { this.status = status; }
        public String getRejectReason() { return rejectReason; }
        public void setRejectReason(String rejectReason) { this.rejectReason = rejectReason; }
        public String getBatchId() { return batchId; }
        public void setBatchId(String batchId) { this.batchId = batchId; }
    }

    public static class PayoutBatch {
        private final String id;
        private final LocalDateTime createdAt;
        private final LocalDateTime scheduledAt;
        private final List<String> payoutIds;
        private final BigDecimal total;
        private BatchStatus status;

        public PayoutBatch(String id, LocalDateTime createdAt, LocalDateTime scheduledAt,
                           List<String> payoutIds, BigDecimal total, BatchStatus status) {
            this.id = id;
            this.createdAt = createdAt;
            this.scheduledAt = scheduledAt;
            this.payoutIds = payoutIds;
            this.total = total;
            this.status = status;
        }

        public String getId() { return id; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public LocalDateTime getScheduledAt() { return scheduledAt; }
        public List<String> getPayoutIds() { return payoutIds; }
        public int getCount() { return payoutIds.size(); }
        public BigDecimal getTotal() { return total; }
        public BatchStatus getStatus() { return status; }
        public void setStatus(BatchStatus status) { this.status = status; }
    }

    public static class FinanceLog {
        private final String id;
        private final LocalDateTime timestamp;
        private final String payoutId;
        private final String batchId;
        private final String walletId;
        private final String policyholder;
        private final PayoutType type;
        private final LogAction action;
        private final String performedBy;
        private final String remark;

        public FinanceLog(String id, LocalDateTime timestamp, String payoutId, String batchId,
                          String walletId, String policyholder, PayoutType type, LogAction action,
                          String performedBy, String remark) {
            this.id = id;
            this.timestamp = timestamp;
            this.payoutId = payoutId;
            this.batchId = batchId;
            this.walletId = walletId;
            this.policyholder = policyholder;
            this.type = type;
            this.action = action;
            this.performedBy = performedBy;
            this.remark = remark;
        }

        public String getId() { return id; }
        public LocalDateTime getTimestamp() { return timestamp; }
        public String getPayoutId() { return payoutId; }
        public String getBatchId() { return batchId; }
        public String getWalletId() { return walletId; }
        public String getPolicyholder() { return policyholder; }
        public PayoutType getType() { return type; }
        public LogAction getAction() { return action; }
        public String getPerformedBy() { return performedBy; }
        public String getRemark() { return remark; }
    }
}
