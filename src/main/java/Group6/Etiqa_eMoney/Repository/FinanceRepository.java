package Group6.Etiqa_eMoney.Repository;

import Group6.Etiqa_eMoney.Domain.Finance.*;

import java.util.List;
import java.util.Optional;

public interface FinanceRepository {
    List<PayoutRequest> findAllRequests();
    Optional<PayoutRequest> findRequestById(String id);

    List<PayoutBatch> findAllBatches();
    Optional<PayoutBatch> findBatchById(String id);
    void saveBatch(PayoutBatch batch);
    String nextBatchId();

    List<FinanceLog> findAllLogs();
    void saveLog(FinanceLog log);
    String nextLogId();

    Optional<Wallet> findWalletById(String walletId);
}