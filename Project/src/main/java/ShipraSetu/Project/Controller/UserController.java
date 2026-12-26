package ShipraSetu.Project.Controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ShipraSetu.Project.Entity.Booking;
import ShipraSetu.Project.Entity.Ghat;
import ShipraSetu.Project.Entity.Issue;
import ShipraSetu.Project.Entity.LostItem;
import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.BookingRepository;
import ShipraSetu.Project.Repository.GhatRepository;
import ShipraSetu.Project.Repository.HotelRepository;
import ShipraSetu.Project.Repository.IssuesRepository;
import ShipraSetu.Project.Repository.LostRepository;
import ShipraSetu.Project.Repository.UserRepository;
import ShipraSetu.Project.Service.GhatService;
import ShipraSetu.Project.Service.HotelService;
import ShipraSetu.Project.Service.IssuesService;
import ShipraSetu.Project.Service.LostItemService;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    HotelService hotelService;
    @Autowired
    HotelRepository hotelRepository;
    @Autowired
    BookingRepository bookingRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    private LostRepository lostRepository;
    @Autowired
    private LostItemService lostItemService;
    @Autowired
    private GhatRepository ghatRepository;
    @Autowired
    private GhatService ghatService;
    @Autowired
    private IssuesRepository issuesRepository;
    @Autowired
    IssuesService issuesService;
    
    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow(); 
    }

    @GetMapping("/dashboard")
    public String getUserDashboard(@RequestParam(required = false) LocalDate date ,Model model , Principal p) {  
            List<Stay> stays = hotelRepository.findAll();
        List<Booking> bookings = bookingRepository.findByUser(me(p));
        model.addAttribute("stays", stays);
        model.addAttribute("bookings", bookings);
        return "stays";
    }

    @GetMapping("/home-page")
    public String homePage(){
        return "home";
    }

    @GetMapping("/issues")
    public String getIssues(Model model){ 
        model.addAttribute("issues", issuesRepository.findAllByOrderByVotesDesc());
        return "issues";
    }

    @PostMapping("/add/issues")
    public String addIssues(@RequestParam String category , @RequestParam String location , @RequestParam String description , RedirectAttributes msg , Principal p){
        issuesService.createIssues(category, location, description, p);
        return "redirect:/issues";
    }

    @PostMapping("/issues/{id}/vote")
    public String addVoteOnIssue(@PathVariable Long id , Principal p){
        issuesService.addVote(id, p);
        return"redirect:/issues";
    }

    @PostMapping("/issues/{id}/status")
    public String issueStatus(@PathVariable Long id, @RequestParam String status) {
        Issue issue= issuesRepository.findById(id).orElseThrow();
        issue.setStatus(status);
        issuesRepository.save(issue);
        return "redirect:/issues";
    }

    @GetMapping("/lost")
    public String getLost(Model model) {
        model.addAttribute("items", lostRepository.findAll());
        return "lost";
    } 
    @PostMapping("/lost/add")
    public String addLostItem(LostItem lostItem) {
        lostItemService.addLostItem(lostItem);
        return "redirect:/lost";
    } 

    @GetMapping("/ghats")
    public String getGhats(Model model) {
        model.addAttribute("ghats", ghatRepository.findAll());
        List<String> order = List.of("LOW", "MEDIUM", "HIGH");
        model.addAttribute("best", ghatRepository.findAll().stream()
                .sorted((g1, g2) -> Integer.compare(order.indexOf(g1.getLevel()), order.indexOf(g2.getLevel())))
                .findFirst()
                .orElse(null));

        return "ghats";
    }

    @PostMapping("/ghats")
    public String addGhat(@RequestParam("name") String name, @RequestParam("level") String level) {
        ghatService.addGhat(name,level);
        return "redirect:/ghats";
    }
    
    @PostMapping("/ghats/{id}/level")
    public String updateGhatLevel(@PathVariable Long id , @RequestParam("level") String level) {
        Ghat ghat = ghatRepository.findById(id).orElse(null);
        if (ghat != null) {
            ghat.setLevel(level);
            ghatRepository.save(ghat);
        }
        return "redirect:/ghats";
    }

    @PostMapping("/stays/{id}/book")
    public String bookHotel(@PathVariable Long id , @RequestParam LocalDate date, Principal p , RedirectAttributes ra){
        Stay s = hotelRepository.findById(id).orElseThrow();

        if (date.isBefore(LocalDate.now())) {
            ra.addFlashAttribute("msg", "Booking not possible: invalid date");
        } else {
            hotelService.hotelBooking(id, date, p);
            ra.addFlashAttribute("msg", "Booking sent to owner");
        }
        return "redirect:/owner/dashboard";
    }
}
