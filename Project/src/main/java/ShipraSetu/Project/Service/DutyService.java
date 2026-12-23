package ShipraSetu.Project.Service;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ShipraSetu.Project.Entity.Duty;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.DutyRepository;
import ShipraSetu.Project.Repository.UserRepository;


@Service
public class DutyService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    DutyRepository dutyRepository;
    
    public void assigneDuty(Long volunteerId, String location, LocalDate date, LocalTime starTime, LocalTime endTime){
        Duty duty = new Duty();
        List<User> users = userRepository.findByRole("VOLUNTEER");
        duty.setVolunteer(userRepository.findById(volunteerId).orElseThrow());
        duty.setLocation(location);
        duty.setDate(date);
        duty.setStartTime(starTime);
        duty.setEndTime(endTime);
        dutyRepository.save(duty);
    }
}
