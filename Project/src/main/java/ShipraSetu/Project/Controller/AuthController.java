package ShipraSetu.Project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Service.UserService;

@Controller
public class AuthController {
    @Autowired
    UserService userService;

    @org.springframework.beans.factory.annotation.Value("${app.admin-secret}") private String secret;

    @GetMapping("/login")
    public String getLogin() {
        return "login";
    }
    @GetMapping("/home-page")
    public String homePage(){
        return "home";
    }
    @GetMapping("/register")
    public String getRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, RedirectAttributes ra) {
        userService.createUser(user.getName(), user.getEmail(),user.getPassword(), user.getRole());
        ra.addFlashAttribute("msg", "Registered! Please login.");
        return "redirect:/login";
    }

    @PostMapping("/admin/register")
    public ResponseEntity<String> adminRegister(@RequestHeader("X-Secret-Key") String key , @RequestBody User user){
        if (!secret.equals(key)) return ResponseEntity.status(403).body("Wrong secret key");
        userService.createAdmin(user.getName() , user.getEmail() , user.getPassword());
        return ResponseEntity.ok("Admin create");
    }
}

