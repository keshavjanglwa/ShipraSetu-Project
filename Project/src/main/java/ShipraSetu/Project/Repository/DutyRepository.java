package ShipraSetu.Project.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ShipraSetu.Project.Entity.Duty;
import ShipraSetu.Project.Entity.User;

public interface DutyRepository extends JpaRepository<Duty , Long>{
        List<Duty> findByVolunteer(User volunteer);
}