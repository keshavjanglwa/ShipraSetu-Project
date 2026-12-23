package ShipraSetu.Project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ShipraSetu.Project.Entity.Role;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Service.UserService;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    UserService userService;
    @org.springframework.beans.factory.annotation.Value("${app.admin-secret}") 
    private String secret;

    @GetMapping("/dashboard")
    public String getAdminDashboard() {
        return "You are in the Admin Dashboard!";
    }
    @PostMapping("/add/volunteer")
    public ResponseEntity<String> addVolunteer(@RequestHeader("X-Secret-Key") String key , @RequestBody User user){
        if (!secret.equals(key)) return ResponseEntity.status(403).body("Wrong secret key");
        userService.createUser(user.getName() , user.getEmail(),user.getPassword(),"VOLUNTEER"); 
        return ResponseEntity.ok("Volunteer is create! ");
    }
}
