package ShipraSetu.Project.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/duty")
public class VolunteerController {

    @GetMapping("/dashboard")
    public String getVolunteerDashboard() { 
        return "You are in the Volunteer Dashboard!";
    }
    
}
