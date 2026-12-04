package Group6.Etiqa_eMoney.Controllers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CustomerController {

    private static final String SAMPLE_NAME = "AHMAD BIN ABU";
    private static final String SAMPLE_EWALLET_ID = "EM-02143865";
    private static final BigDecimal SAMPLE_BALANCE = new BigDecimal("1250.00");

    private void addCustomerData(Model model) {
        model.addAttribute("customerName", SAMPLE_NAME);
        model.addAttribute("ewalletId", SAMPLE_EWALLET_ID);
        model.addAttribute("balance", SAMPLE_BALANCE);
    }

    @GetMapping("/customer") 
    public String home() {
        return "redirect:/customer/manageclaim";
    }

    @GetMapping("/customer/managefund")
    public String manageFund(Model model) {
        addCustomerData(model);
        return "customer/cust-managefund";
    }

    @GetMapping("/customer/manageclaim")
    public String manageClaim(@RequestParam(defaultValue = "list") String view, Model model) {  
        addCustomerData(model);
        model.addAttribute("view", view);
        return "customer/cust-claim";
    }

    @PostMapping("/customer/manageclaim")
    public String submitClaim(
            @RequestParam(required = false) String policyNumber,
            @RequestParam(required = false) String claimType,
            @RequestParam(required = false) String incidentDate,
            @RequestParam(required = false) BigDecimal claimAmount,
            @RequestParam(value = "supportingDoc", required = false) MultipartFile[] supportingDocs,
            RedirectAttributes redirectAttributes) {

            List<String> uploadedFiles = new ArrayList<>();
            if (supportingDocs != null) {
                for (MultipartFile file : supportingDocs) {
                    if (!file.isEmpty()) {
                        uploadedFiles.add(file.getOriginalFilename());
                    }
                }
            }

        redirectAttributes.addFlashAttribute("policyNumber", policyNumber);
        redirectAttributes.addFlashAttribute("claimType", claimType);
        redirectAttributes.addFlashAttribute("incidentDate", incidentDate);
        redirectAttributes.addFlashAttribute("claimAmount", claimAmount);
        redirectAttributes.addFlashAttribute("uploadedFiles", uploadedFiles);
    
        return "redirect:/customer/manageclaim?view=summary";
    }

    @GetMapping("/customer/withdrawfund")
    public String withdrawFund(@RequestParam(defaultValue = "1") int step, Model model) {
        addCustomerData(model);
        model.addAttribute("step", step);
        return "customer/cust-withdraw";
    }

    @PostMapping("/customer/withdrawfund")
    public String processWithdrawStep(
            @RequestParam(defaultValue = "1") int step,
            @RequestParam(required = false) String bankName,
            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) BigDecimal amount,
            @RequestParam(required = false) String pin,
            @RequestParam(required = false) String otp,
            Model model) {

        addCustomerData(model);

        model.addAttribute("step", step);
        model.addAttribute ("bankName", bankName);
        model.addAttribute ("accountNumber", accountNumber);
        model.addAttribute ("amount", amount);
        model.addAttribute("pin", pin);
        model.addAttribute("otp", otp);
        
        return "customer/cust-withdraw";
    }

}