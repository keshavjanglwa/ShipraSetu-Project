package ShipraSetu.Project.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import ShipraSetu.Project.Entity.Ghat;
import ShipraSetu.Project.Entity.LostItem;
import ShipraSetu.Project.Repository.GhatRepository;
import ShipraSetu.Project.Repository.LostRepository;
import ShipraSetu.Project.Service.GhatService;
import ShipraSetu.Project.Service.LostItemService;

@Controller
public class CommunityController { 
    @Autowired
    private LostRepository lostRepository;
    @Autowired
    private LostItemService lostItemService;
    @Autowired
    private GhatRepository ghatRepository;
    @Autowired
    private GhatService ghatService;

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
}