package ShipraSetu.Project.Service;
import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ShipraSetu.Project.Entity.Issue;
import ShipraSetu.Project.Entity.User;
import ShipraSetu.Project.Repository.IssuesRepository;
import ShipraSetu.Project.Repository.UserRepository;
@Service
public class IssuesService {
    @Autowired
    IssuesRepository issuesRepository;
    @Autowired
    UserRepository userRepository;

    private User me(Principal p) { 
        return userRepository.findByEmail(p.getName()).orElseThrow();
    }

    public void createIssues(String category, String location, String description , Principal p){
        Issue issue = new Issue();
        issue.setCategory(category);
        issue.setDescription(description);
        issue.setLocation(location);
        issue.setStatus("OPEN");
        issue.setUser(me(p));
        issuesRepository.save(issue);
    }
    
    public void addVote( Long id , Principal p){
        Issue issue = issuesRepository.findById(id).orElseThrow();
        issue.getVoters().add(me(p).getId());
        issue.setVotes(issue.getVoters().size());
        issuesRepository.save(issue);
    }
}
