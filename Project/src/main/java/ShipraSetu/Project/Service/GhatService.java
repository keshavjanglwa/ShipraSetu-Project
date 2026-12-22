package ShipraSetu.Project.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ShipraSetu.Project.Entity.Ghat;
import ShipraSetu.Project.Repository.GhatRepository;

@Service
public class GhatService {

  @Autowired
  private GhatRepository ghatRepository;
    
    public void addGhat(String name, String level) {
      Ghat ghat = new Ghat();
      ghat.setName(name);
      ghat.setLevel(level);
      ghatRepository.save(ghat);

    } 
}
