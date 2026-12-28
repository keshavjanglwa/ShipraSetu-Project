package ShipraSetu.Project.Controller;

import java.net.http.HttpClient.Redirect;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ShipraSetu.Project.Entity.Booking;
import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.BookingRepository;
import ShipraSetu.Project.Repository.HotelRepository;
import ShipraSetu.Project.Repository.UserRepository;
import ShipraSetu.Project.Service.HotelService;

@Controller
@RequestMapping("/hotel")
public class HotelController {
    @Autowired
    HotelService hotelService;
    @Autowired
    HotelRepository hotelRepository;
    @Autowired
    BookingRepository bookingRepository;
    @Autowired
    UserRepository userRepository;
    
    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow(); 
    }
    
    @GetMapping("/hotel/add")
    public String addHotel(){
        return "hotel";
    }

    @GetMapping("/dashboard")
    public String getHotelDashboard(@RequestParam(required = false) LocalDate date ,Model model , Principal p) {
        if (date == null) date = LocalDate.now();
        List<Stay> stays = hotelRepository.findByOwner(me(p));
        List<Booking> bookings = bookingRepository.findByStayOwner(me(p));
        model.addAttribute("stays", stays);
        model.addAttribute("bookings", bookings);
        model.addAttribute("date", date);
        return "hotel";
    }

    @PostMapping("/stays")
    public String addStay(@RequestParam String name , @RequestParam String type, @RequestParam String address , @RequestParam int rooms , @RequestParam int capacity , @RequestParam int price , Principal p, RedirectAttributes ra){
        hotelService.createStay(name, type, address, rooms, capacity, price, p);
        ra.addFlashAttribute("msg", "Stay submitted for verification");
        return "redirect:/hotel/dashboard";
    }

    @PostMapping("/bookings/{id}")
    public String decide(@PathVariable Long id, @RequestParam boolean approve, Principal p, RedirectAttributes ra) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        if (!booking.getStay().getOwner().getId().equals(me(p).getId()))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN); 
        
        else {
            booking.setStatus(approve ? "APPROVED" : "REJECTED");
            bookingRepository.save(booking);
            ra.addFlashAttribute("msg", approve ? "Booking approved" : "Booking rejected");
        }
        return "redirect:/hotel/dashboard";
    }
}
