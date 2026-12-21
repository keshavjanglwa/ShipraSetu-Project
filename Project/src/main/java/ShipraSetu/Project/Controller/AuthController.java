package ShipraSetu.Project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ShipraSetu.Project.Service.UserService;

@Controller
public class AuthController {
    @Autowired
    UserService userService;

    @GetMapping("/login")
    public String getLogin() {
        return "login";
    }
    @GetMapping("/register")
    public String getRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String email, @RequestParam String password,
                           @RequestParam String role, RedirectAttributes ra) {
        if (!role.equals("OWNER")) role = "USER";
        userService.createUser(name, email, password, role);
        ra.addFlashAttribute("msg", "Registered! Please login.");
        return "redirect:/login";
    }
}

