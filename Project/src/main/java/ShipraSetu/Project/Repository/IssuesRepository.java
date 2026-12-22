package ShipraSetu.Project.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ShipraSetu.Project.Entity.Issue;

public interface IssuesRepository extends JpaRepository<Issue , Long> {
    
    Optional<Issue> findById(Long id);
    List<Issue> findAllByOrderByVotesDesc();

}
