package Group6.Etiqa_eMoney.Controllers;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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

    @GetMapping("/customer/withdrawfund/confirm")
    public String withdrawFundConfirm(Model model) {
        addCustomerData(model);
        return "cust-withdraw-confirm";
    }

    @GetMapping("/customer/withdrawfund/pin")
    public String withdrawFundPin(Model model) {
        addCustomerData(model);
        return "cust-withdraw-pin";
    }

    @GetMapping("/customer/withdrawfund/otp")
    public String withdrawFundOtp(Model model) {
        addCustomerData(model);
        return "cust-withdraw-otp";
    }

    @GetMapping("/customer/withdrawfund/success")
    public String withdrawFundSuccess(Model model) {
        addCustomerData(model);
        return "cust-withdraw-success";
    }
}