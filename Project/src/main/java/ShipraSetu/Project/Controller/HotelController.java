package ShipraSetu.Project.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/owner")
public class HotelController {

    @GetMapping("/dashboard")
    public String getHotelDashboard() {
        return "You are in the Hotel Dashboard!";
    }
    
}
