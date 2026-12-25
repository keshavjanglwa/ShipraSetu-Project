package ShipraSetu.Project.Service;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.HotelRepository;
import ShipraSetu.Project.Repository.UserRepository;

@Service
public class HotelService {
    @Autowired
    HotelRepository hotelRepository;

    @Autowired
    UserRepository userRepository;
    
    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow(); 
    }

    public void createStay(String name , String type , String address ,int rooms , int capacity , int price , Principal p){
        Stay stay = new Stay();
        stay.setOwner(me(p));
        stay.setName(name);
        stay.setType(type);
        stay.setAddress(address);
        stay.setRooms(rooms);
        stay.setCapacity(capacity);
        stay.setPrice(price);
        hotelRepository.save(stay);  
    }
}
