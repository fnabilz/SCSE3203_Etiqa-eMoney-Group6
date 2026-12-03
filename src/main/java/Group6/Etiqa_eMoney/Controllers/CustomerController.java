package Group6.Etiqa_eMoney.Controllers;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CustomerController {

    private static final String SAMPLE_NAME = "NUR ADREENA BINTI MOHAMMAD FIRDAUS";
    private static final String SAMPLE_EWALLET_ID = "EM-02143865";
    private static final BigDecimal SAMPLE_BALANCE = new BigDecimal("1250.00");

    private void addCustomerData(Model model) {
        model.addAttribute("customerName", SAMPLE_NAME);
        model.addAttribute("ewalletId", SAMPLE_EWALLET_ID);
        model.addAttribute("balance", SAMPLE_BALANCE);
    }

    @GetMapping("/customer/managefund")
    public String manageFund(Model model) {
        addCustomerData(model);
        return "cust-managefund";
    }

    @GetMapping("/customer/manageclaim")
    public String manageClaim(Model model) {
        addCustomerData(model);
        return "cust-claim";
    }

    @PostMapping("/customer/manageclaim")
    public String submitClaim(
            @RequestParam(required = false) String policyNumber,
            @RequestParam(required = false) String claimType,
            @RequestParam(required = false) String incidentDate,
            @RequestParam(required = false) BigDecimal claimAmount,
            @RequestParam(required = false) String location,
            @RequestParam(value = "supportingDoc", required = false) MultipartFile supportingDoc,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("policyNumber", policyNumber);
        redirectAttributes.addFlashAttribute("claimType", claimType);
        redirectAttributes.addFlashAttribute("incidentDate", incidentDate);
        redirectAttributes.addFlashAttribute("claimAmount", claimAmount);
        redirectAttributes.addFlashAttribute("location", location);
        redirectAttributes.addFlashAttribute("fileName",
                (supportingDoc != null && !supportingDoc.isEmpty()) ? supportingDoc.getOriginalFilename() : "None");
        redirectAttributes.addFlashAttribute("description", description);
        return "redirect:/customer/manageclaim/success";
    }

    @GetMapping("/customer/manageclaim/success")
    public String claimSuccess(Model model) {
        addCustomerData(model);
        return "cust-claim-success";
    }

    @GetMapping("/customer/withdrawfund")
    public String withdrawFund(Model model) {
        addCustomerData(model);
        return "cust-withdraw";
    }

    @PostMapping("/customer/withdrawfund/confirm")
    public String withdrawFundConfirm(
            @RequestParam(required = false) String bankName,
            @RequestParam(required = false) String accountNumber,
            Model model) {
        addCustomerData(model);
        model.addAttribute("bankName", bankName);
        model.addAttribute("accountNumber", accountNumber);
        return "cust-withdraw-confirm";
    }

    @GetMapping("/customer/withdrawfund/confirm")
    public String withdrawFundConfirm(Model model) {
        addCustomerData(model);
        return "cust-withdraw-confirm";
    }

    @PostMapping("/customer/withdrawfund/pin")
    public String withdrawFundPin(
            @RequestParam(required = false) String bankName,
            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) BigDecimal amount,
            Model model) {
        addCustomerData(model);
        model.addAttribute("bankName", bankName);
        model.addAttribute("accountNumber", accountNumber);
        model.addAttribute("amount", amount);
        return "cust-withdraw-pin";
    }

    @GetMapping("/customer/withdrawfund/pin")
    public String withdrawFundPin(Model model) {
        addCustomerData(model);
        return "cust-withdraw-pin";
    }

    @PostMapping("/customer/withdrawfund/otp")
    public String withdrawFundOtp(
            @RequestParam(required = false) String bankName,
            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) BigDecimal amount,
            @RequestParam(required = false) String pin,
            Model model) {
        addCustomerData(model);
        model.addAttribute("bankName", bankName);
        model.addAttribute("accountNumber", accountNumber);
        model.addAttribute("amount", amount);
        model.addAttribute("pin", pin);
        return "cust-withdraw-otp";
    }

    @GetMapping("/customer/withdrawfund/otp")
    public String withdrawFundOtp(Model model) {
        addCustomerData(model);
        return "cust-withdraw-otp";
    }

    @PostMapping("/customer/withdrawfund")
    public String submitWithdrawFund(
            @RequestParam(required = false) String bankName,
            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) BigDecimal amount,
            @RequestParam(required = false) String otp,
            RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("bankName", bankName);
        redirectAttributes.addFlashAttribute("accountNumber", accountNumber);
        redirectAttributes.addFlashAttribute("amount", amount);
        redirectAttributes.addFlashAttribute("message",
                "Withdrawal request received (Phase 1 placeholder - no funds were moved).");
        return "redirect:/customer/withdrawfund/success";
    }

    @GetMapping("/customer/withdrawfund/success")
    public String withdrawFundSuccess(Model model) {
        addCustomerData(model);
        return "cust-withdraw-success";
    }
}