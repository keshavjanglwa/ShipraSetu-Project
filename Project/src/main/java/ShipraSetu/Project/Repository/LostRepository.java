package ShipraSetu.Project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ShipraSetu.Project.Entity.LostItem;

@Repository
public interface LostRepository extends JpaRepository<LostItem, Long> {

}
