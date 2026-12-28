package ShipraSetu.Project.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ShipraSetu.Project.Entity.Booking;
import ShipraSetu.Project.Entity.Stay;
import ShipraSetu.Project.Entity.User;

public interface BookingRepository extends JpaRepository<Booking,Long>{
    List<Booking> findByUser(User user);
    List<Booking> findByStay(Stay stay);
    List<Booking> findByStayOwner(User me);
}
