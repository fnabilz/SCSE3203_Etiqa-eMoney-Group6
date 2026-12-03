package Group6.Etiqa_eMoney.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FinanceController {
    
    @GetMapping("/request")
    public String getPayoutRequestPage() {
        return "request";
    }

    @GetMapping("/batches")
    public String getPayoutBatchesPage() {
        return "batches";
    }

    @GetMapping("/logs")
    public String getFinanceLogsPage() {
        return "financelogs";
    }
}
