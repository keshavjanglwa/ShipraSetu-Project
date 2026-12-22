package ShipraSetu.Project.Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id ;

    @ManyToOne
    private User user;
    
    private String category, location, status;
    @Column(length = 1000) 
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<Long> voters = new HashSet<>();
    private int votes;
}
