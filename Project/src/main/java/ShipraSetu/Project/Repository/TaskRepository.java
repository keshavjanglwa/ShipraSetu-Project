package ShipraSetu.Project.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ShipraSetu.Project.Entity.Task;
import ShipraSetu.Project.Entity.User;

public interface TaskRepository extends JpaRepository<Task,Long>{
    
   List<Task> findByVolunteer(User volunteer);

}