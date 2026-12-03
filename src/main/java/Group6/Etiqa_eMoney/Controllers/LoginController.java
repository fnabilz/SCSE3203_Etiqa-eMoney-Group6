package Group6.Etiqa_eMoney.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller 
public class LoginController {
    @GetMapping("/login")
    public String getLoginPage() {
        return "auth/login";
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
    
}
