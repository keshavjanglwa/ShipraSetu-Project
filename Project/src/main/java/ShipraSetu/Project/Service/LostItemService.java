package ShipraSetu.Project.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ShipraSetu.Project.Entity.LostItem;
import ShipraSetu.Project.Repository.LostRepository;

@Service
public class LostItemService {

    @Autowired
    LostRepository lostItemRepository;

    public void addLostItem(LostItem lostItem) {
        LostItem item = new LostItem();
        item.setUser(lostItem.getUser());
        item.setDescription(lostItem.getDescription());
        item.setTitle(lostItem.getTitle());
        item.setAge(lostItem.getAge());
        item.setLocation(lostItem.getLocation());
        item.setContact(lostItem.getContact());
        item.setType(lostItem.getType());
        // item.setPhoto(lostItem.getPhoto());
        item.setStatus(lostItem.getStatus());
        lostItemRepository.save(item);
    }
    
}
