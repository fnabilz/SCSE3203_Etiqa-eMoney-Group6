package Group6.Etiqa_eMoney.Controllers;

import Group6.Etiqa_eMoney.Domain.Finance.PayoutRequest;
import Group6.Etiqa_eMoney.Service.FinanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/finance")
public class FinanceController {

    private static final String OFFICER = "Finance Officer";

    private final FinanceService store;

    public FinanceController(FinanceService store) {
        this.store = store;
    }

    @GetMapping
    public String home() {
        return "redirect:/finance/requests";
    }

    // ================= UC007 - Validate Payout Request =================
    @GetMapping("/requests")
    public String requests(@RequestParam(defaultValue = "") String status,
                           @RequestParam(required = false) String selected,
                           Model model) {
        model.addAttribute("requests", store.getRequests(status));
        model.addAttribute("counts", store.requestCounts());
        model.addAttribute("status", status);
        if (selected != null) {
            PayoutRequest r = store.findRequest(selected);
            if (r != null) {
                model.addAttribute("selected", r);
                model.addAttribute("checks", store.runChecks(r));
                model.addAttribute("allPassed", store.allPassed(r));
            }
        }
        return "finance/finance-requests";
    }

    @PostMapping("/requests/{id}/validate")
    public String validate(@PathVariable String id, RedirectAttributes ra) {
        String error = store.validate(id, OFFICER);
        flash(ra, error, "Payout " + id + " validated and ready for batching.");
        return "redirect:/finance/requests?selected=" + id;
    }

    @PostMapping("/requests/{id}/reject")
    public String reject(@PathVariable String id, @RequestParam String reason, RedirectAttributes ra) {
        String error = store.reject(id, reason, OFFICER);
        flash(ra, error, "Payout " + id + " rejected.");
        return "redirect:/finance/requests?selected=" + id;
    }

    // ================= UC008 - Process Payout Batch =================
    @GetMapping("/batches")
    public String batches(Model model) {
        List<PayoutRequest> ready = store.readyForBatch();
        BigDecimal readyTotal = ready.stream().map(PayoutRequest::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("ready", ready);
        model.addAttribute("readyTotal", readyTotal);
        model.addAttribute("batches", store.getBatches());
        model.addAttribute("defaultTime", LocalDateTime.now().plusHours(1).withMinute(0)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")));
        return "finance/finance-batches";
    }

    @PostMapping("/batches/create")
    public String createBatch(@RequestParam(required = false) List<String> ids,
                              @RequestParam(required = false)
                              @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime scheduledAt,
                              RedirectAttributes ra) {
        String error = store.createBatch(ids, scheduledAt, OFFICER);
        flash(ra, error, "Batch created and scheduled.");
        return "redirect:/finance/batches";
    }

    @PostMapping("/batches/{id}/process")
    public String process(@PathVariable String id, RedirectAttributes ra) {
        String error = store.processBatch(id, OFFICER);
        flash(ra, error, "Batch " + id + " processed. Check the finance logs for each payout.");
        return "redirect:/finance/batches";
    }

    @PostMapping("/batches/{id}/cancel")
    public String cancel(@PathVariable String id, RedirectAttributes ra) {
        String error = store.cancelBatch(id, OFFICER);
        flash(ra, error, "Batch " + id + " cancelled. Its payouts are ready to batch again.");
        return "redirect:/finance/batches";
    }

    // ================= UC009 - View and Search Finance Logs =================
    @GetMapping("/logs")
    public String logs(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "") String type,
                       @RequestParam(defaultValue = "") String action,
                       @RequestParam(defaultValue = "") String from,
                       @RequestParam(defaultValue = "") String to,
                       @RequestParam(defaultValue = "") String batchId,
                       @RequestParam(required = false) String selected,
                       Model model) {
        LocalDate fromDate = from.isBlank() ? null : LocalDate.parse(from);
        LocalDate toDate = to.isBlank() ? null : LocalDate.parse(to);
        if (fromDate != null && toDate != null && fromDate.isAfter(toDate)) {
            model.addAttribute("error", "The start date must be on or before the end date.");
            model.addAttribute("logs", List.of());
        } else {
            model.addAttribute("logs", store.searchLogs(q, type, action, fromDate, toDate, batchId));
        }
        model.addAttribute("actions", List.of("REQUESTED", "VALIDATED", "REJECTED", "BATCHED", "CREDITED", "FAILED", "BATCH_CANCELLED"));
        model.addAttribute("q", q);
        model.addAttribute("type", type);
        model.addAttribute("action", action);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("batchId", batchId);
        if (selected != null && !selected.isBlank()) {
            model.addAttribute("selected", selected);
            model.addAttribute("history", store.historyOf(selected));
        }
        return "finance/finance-logs";
    }

    private void flash(RedirectAttributes ra, String error, String success) {
        if (error != null) ra.addFlashAttribute("error", error);
        else ra.addFlashAttribute("success", success);
    }
}