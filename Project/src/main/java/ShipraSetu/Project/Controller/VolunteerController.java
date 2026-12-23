package ShipraSetu.Project.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.DutyRepository;
import ShipraSetu.Project.Repository.UserRepository;

@Controller
@RequestMapping("/duty")
public class VolunteerController {
    @Autowired
    DutyRepository dutyRepository;
    @Autowired
    UserRepository userRepository;
    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow(); 
    }

    @GetMapping("/dashboard")
    public String getVolunteerDashboard() { 
        return "You are in the Volunteer Dashboard!";
    }  

    @GetMapping("/duties")
    public String duty(Model model , Principal p){
        model.addAttribute("duties", dutyRepository.findByVolunteer(me(p)));
        return "duty";
        
    }
}
