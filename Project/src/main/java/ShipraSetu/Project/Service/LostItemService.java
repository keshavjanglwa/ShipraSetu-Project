package ShipraSetu.Project.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ShipraSetu.Project.Entity.LostItem;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.LostRepository;

@Service
public class LostItemService {

    @Autowired
    LostRepository lostItemRepository;

    public void addLostItem(LostItem lostItem, User user) {
        LostItem item = new LostItem();
        item.setUser(user);
        item.setDescription(lostItem.getDescription());
        item.setTitle(lostItem.getTitle());
        item.setAge(lostItem.getAge());
        item.setLocation(lostItem.getLocation());
        item.setContact(lostItem.getContact());
        item.setType(lostItem.getType());
        // item.setPhoto(lostItem.getPhoto());
        item.setStatus("NOT FOUND");
        lostItemRepository.save(item);
    }
    
}
