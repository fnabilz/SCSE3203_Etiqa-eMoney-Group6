package Group6.Etiqa_eMoney.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Group6.Etiqa_eMoney.Domain.UserProfile;



@Controller 
public class AuthController {

    public String resolveRoleFromEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "FAILED";
        }

        String normalizedEmail = email.trim().toLowerCase();
        String domain = normalizedEmail.substring(normalizedEmail.indexOf("@") + 1);

        return switch (domain) {
            case "etiqa-admin.com" -> "ADMIN";
            case "etiqa-finance.com" -> "FINANCE";
            case "etiqa-claims.com" -> "CLAIMS";
            default -> "CUSTOMER";
        };
    }

    @GetMapping("/")
    public String reDirectLogin() {
        return "redirect:/login";
    }
    

    @GetMapping("/login")
    public String getLoginPage(@RequestParam(defaultValue = "false") boolean loginFailed, Model model) {
        model.addAttribute("loginFailed", loginFailed);
        return "auth/login";
    }

    @PostMapping("/login")
    public String loginPage(@RequestParam String email) {

        String role = resolveRoleFromEmail(email);

        if ("FINANCE".equals(role)) {
            return "redirect:/finance/requests";
        } else if ("CLAIMS".equals(role)) {
            return "redirect:/claims/queue";
        } else if ("CUSTOMER".equals(role)) {
            return "redirect:/customer/manageclaim";
        } else if ("ADMIN".equals(role)) {
            return "redirect:/admin/logs";
        } else {
            return "redirect:/login?loginFailed=true";
        }
    }
    
    
    @GetMapping("/signup")
    public String getSignUpPage(@RequestParam(defaultValue = "NONE") String accountCreated, Model model) {
        model.addAttribute("accountCreated", accountCreated);
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String processSignUp(@RequestParam String fullName,
                                @RequestParam String email,
                                @RequestParam String phone,
                                @RequestParam String password) 
    {
        // do stuff later
        return "redirect:/signup?accountCreated=SUCCESS";
    }


    @GetMapping("/account")
    public String showAccountPage(@RequestParam(defaultValue = "Customer") String role, Model model) {
        UserProfile profile = UserProfile.getByRole(role);

        model.addAttribute("role", profile.role());
        model.addAttribute("fullName", profile.fullName());
        model.addAttribute("email", profile.email());
        model.addAttribute("phoneNumber", profile.phoneNumber());
        model.addAttribute("idNumber", profile.idNumber());

        return "auth/account";
    }

   @PostMapping("/account/update")
    public String updateAccount(@RequestParam(defaultValue = "Customer") String role) {
        return "redirect:/account?role=" + role;
    }

    @PostMapping("/account/password")
    public String updatePassword(@RequestParam(defaultValue = "Customer") String role) {
        return "redirect:/account?role=" + role;
    }
    
}
