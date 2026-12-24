package ShipraSetu.Project.Controller;

import java.security.Principal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import ShipraSetu.Project.Entity.Duty;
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
    
    @PostMapping("/duty/{id}/check")
    public String check(@PathVariable Long id, Principal p) {

        Duty duty = dutyRepository.findById(id).orElseThrow();
        if (!duty.getVolunteer().getId().equals(me(p).getId())) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        if (duty.getCheckIn() == null) duty.setCheckIn(LocalDateTime.now());
        else if (duty.getCheckOut() == null) duty.setCheckOut(LocalDateTime.now());
        dutyRepository.save(duty);
        return "/duty";
    }
}
