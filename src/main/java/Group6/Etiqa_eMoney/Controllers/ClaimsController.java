package Group6.Etiqa_eMoney.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller 
@RequestMapping("/claims")
public class ClaimsController {

    @GetMapping
    public String home() {
        return "redirect:/claims/queue";
    }

    @GetMapping("/queue")
    public String queue(@RequestParam(defaultValue = "") String status,
                        @RequestParam(required = false) String selected,
                        Model model) {
        model.addAttribute("status", status);
        model.addAttribute("selected", selected != null ? selected : "CLM-3001");
        return "claims/claims-queue";
    }

    @GetMapping("/review")
    public String review(@RequestParam(defaultValue = "CLM-3001") String id, Model model) {
        model.addAttribute("claimId", id);
        return "claims/claims-review";
    }

    @GetMapping("/compliance")
    public String compliance(@RequestParam(required = false) String selected, Model model) {
        model.addAttribute("selected", selected != null ? selected : "CLM-3002");
        return "claims/claims-compliance";
    }
    
    @GetMapping("/logs")
    public String logs(@RequestParam(required = false) String selected, Model model) {
        model.addAttribute("selected", selected != null ? selected : "CLM-3001");
        return "claims/claims-logs";
    }
}