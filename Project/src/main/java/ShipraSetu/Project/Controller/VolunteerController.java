package ShipraSetu.Project.Controller;

import java.security.Principal;
import java.time.LocalDateTime;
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
import ShipraSetu.Project.Entity.Duty;
import ShipraSetu.Project.Entity.Ghat;
import ShipraSetu.Project.Entity.Issue;
import ShipraSetu.Project.Entity.LostItem;
import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.Task;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.BookingRepository;
import ShipraSetu.Project.Repository.DutyRepository;
import ShipraSetu.Project.Repository.GhatRepository;
import ShipraSetu.Project.Repository.HotelRepository;
import ShipraSetu.Project.Repository.IssuesRepository;
import ShipraSetu.Project.Repository.LostRepository;
import ShipraSetu.Project.Repository.TaskRepository;
import ShipraSetu.Project.Repository.UserRepository;
import ShipraSetu.Project.Service.GhatService;

@Controller
@RequestMapping("/volunteer")
public class VolunteerController {
    @Autowired
    DutyRepository dutyRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    TaskRepository taskRepository;
    @Autowired
    GhatRepository ghatRepository;
    @Autowired
    IssuesRepository issuesRepository;
    @Autowired
    GhatService ghatService;
    @Autowired
    LostRepository lostRepository;
    @Autowired
    HotelRepository hotelRepository;
    @Autowired 
    BookingRepository bookingRepository;

    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow(); 
    }

    @GetMapping("/dashboard")
    public String duty(Model model , Principal p){
        model.addAttribute("duties", dutyRepository.findByVolunteer(me(p)));
        model.addAttribute("tasks", taskRepository.findByVolunteer(me(p)));
        return "duty";
    }
    
    @PostMapping("/duty/{id}/check")
    public String check(@PathVariable Long id, Principal p) {
        Duty duty = dutyRepository.findById(id).orElseThrow();
        if (!duty.getVolunteer().getId().equals(me(p).getId())) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        if (duty.getCheckIn() == null) duty.setCheckIn(LocalDateTime.now());
        else if (duty.getCheckOut() == null) duty.setCheckOut(LocalDateTime.now());
        dutyRepository.save(duty);
        return "redirect:/volunteer/dashboard";
    }
 
    @PostMapping("/tasks/{id}")
    public String taskDone(@PathVariable Long id , Principal p){
        Task task = taskRepository.findById(id).orElseThrow();
        task.setDone(true);
        taskRepository.save(task);
        return "redirect:/volunteer/dashboard";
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
        return "redirect:/volunteer/ghats";
    }

    @PostMapping("/ghats/{id}/level")
    public String updateGhatLevel(@PathVariable Long id , @RequestParam("level") String level) {
        Ghat ghat = ghatRepository.findById(id).orElse(null);
        if (ghat != null) {
            ghat.setLevel(level);
            ghatRepository.save(ghat);
        }
        return "redirect:/volunteer/ghats";
    }

    @GetMapping("/lost")
    public String lost(Model model) {
        model.addAttribute("items", lostRepository.findAll());
        return "lost";
    }

    @PostMapping("/lost/{id}/status")
    public String lostStatus(@PathVariable Long id, @RequestParam String status) {
        LostItem item = lostRepository.findById(id).orElseThrow();
        item.setStatus(status);
        lostRepository.save(item);
        return "redirect:/volunteer/lost";
    }

    @GetMapping("/issues")
    public String getIssues(Model model){ 
        model.addAttribute("issues", issuesRepository.findAllByOrderByVotesDesc());
        return "issues";
    }

    @PostMapping("/issues/{id}/status")
    public String issueStatus(@PathVariable Long id, @RequestParam String status) {
        Issue issue= issuesRepository.findById(id).orElseThrow();
        issue.setStatus(status);
        issuesRepository.save(issue);
        return "redirect:/volunteer/issues";
    } 

    @GetMapping("/verify")
    public String verify(Model model) {
        model.addAttribute("stays", hotelRepository.findAll());
        return "verify";
    }

    @PostMapping("/verify/{id}")
    public String verify(@PathVariable Long id, @RequestParam boolean accept) {
        Stay s = hotelRepository.findById(id).orElseThrow();
        if (s.getStatus().equals("PENDING")) {
            s.setStatus(accept ? "ACCEPTED" : "REJECTED");
            hotelRepository.save(s);
        }
        return "redirect:/volunteer/verify";
    }
}
