package ShipraSetu.Project.Repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.User;

public interface HotelRepository extends JpaRepository<Stay , Long> {
    List<Stay> findByStatus(String status);
    List<Stay> findByOwner(User me);

} 