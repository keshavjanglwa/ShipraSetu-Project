package ShipraSetu.Project.Controller;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javax.management.relation.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.task.TaskRejectedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ShipraSetu.Project.Entity.Duty;
import ShipraSetu.Project.Entity.Task;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.DutyRepository;
import ShipraSetu.Project.Repository.TaskRepository;
import ShipraSetu.Project.Repository.UserRepository;
import ShipraSetu.Project.Service.DutyService;
import ShipraSetu.Project.Service.UserService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    UserService userService;
    @Autowired
    DutyService dutyService;
    @Autowired
    UserRepository userRepository;
    @Autowired
    DutyRepository dutyRepository;
    @Autowired
    TaskRepository taskRepository;

    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow(); 
    }

    @org.springframework.beans.factory.annotation.Value("${app.admin-secret}") 
    private String secret;

    @GetMapping("/dashboard")
    public String getAdminDashboard(Model model) {
        List<User> volunteer = userRepository.findByRole("VOLUNTEER");
        List<Duty> duties = dutyRepository.findAll();
        List<Task> tasks = taskRepository.findAll();
        model.addAttribute("volunteers" , volunteer);
        model.addAttribute("duties" , duties);
        model.addAttribute("tasks", tasks);
        return "admin";
    }

    @PostMapping("/add/volunteer")
    public String addVolunteer(@ModelAttribute User user){
        userService.createUser(user.getName() , user.getEmail(),user.getPassword(),"VOLUNTEER"); 
        return "admin";
    }

    @PostMapping("/add/duties")
    public String addDutyes(@RequestParam Long volunteerId , @RequestParam String location ,
                            @RequestParam LocalDate date , @RequestParam LocalTime startTime , @RequestParam LocalTime endTime){
        dutyService.assigneDuty(volunteerId, location, date, startTime, endTime);
        return "admin";
    }

    @PostMapping("/tasks")
    public String addTask( @RequestParam Long volunteerId , @RequestParam String title ){
        dutyService.createTask(volunteerId, title);
        return "admin";
    } 
}
