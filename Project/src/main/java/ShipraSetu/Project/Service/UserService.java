package ShipraSetu.Project.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ShipraSetu.Project.Entity.Role;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;

    public void createUser(String name, String email, String password, String role) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        
        if(role.equals("USER")){
            user.setRole(Role.USER);
        }
        else if (role.equals("VOLUNTEER")){
            user.setRole(Role.VOLUNTEER);
        
        }else if(role.equals("OWNER")){
            user.setRole(Role.OWNER);
        }
        userRepository.save(user);
    }
    public void createAdmin(String name , String email , String password){
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.ADMIN);
        userRepository.save(user);
    }
}
