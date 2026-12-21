package ShipraSetu.Project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import ShipraSetu.Project.Entity.LostItem;
import ShipraSetu.Project.Repository.LostRepository;
import ShipraSetu.Project.Service.LostItemService;

@Controller
public class CommunityController {
    @Autowired
    private LostRepository lostRepository;
    @Autowired
    private LostItemService lostItemService;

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
}
