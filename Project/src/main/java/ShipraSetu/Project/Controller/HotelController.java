package ShipraSetu.Project.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ShipraSetu.Project.Service.HotelService;

@Controller
@RequestMapping("/owner")
public class HotelController {
    @Autowired
    HotelService hotelService;

    @GetMapping("/dashboard")
    public String getHotelDashboard() {
        return "owner";
    }
    @PostMapping("/stays")
    public String addStay(@RequestParam String name , @RequestParam String type, @RequestParam String address , @RequestParam int rooms , @RequestParam int capacity , @RequestParam int price , Principal p ){
        hotelService.createStay(name, type, address, rooms, capacity, price, p);
        return "redirect:/owner/dashboard";
    }   
} 
