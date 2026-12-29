package ShipraSetu.Project.Service;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;

import ShipraSetu.Project.Entity.Booking;
import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.BookingRepository;
import ShipraSetu.Project.Repository.HotelRepository;
import ShipraSetu.Project.Repository.UserRepository;

@Service
public class HotelService {
    @Autowired
    HotelRepository hotelRepository;

    @Autowired
    UserRepository userRepository;
    @Autowired 
    BookingRepository bookingRepository;
    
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
        stay.setStatus("PENDING");
        hotelRepository.save(stay);  
    }
    
    public void hotelBooking( Long id , LocalDate date , Principal p){
        Stay s = hotelRepository.findById(id).orElseThrow();
            Booking b = new Booking();
            b.setStay(s);
            b.setUser(me(p));
            b.setDate(date);
            b.setStatus("PENDING");
            bookingRepository.save(b);
    }
}
