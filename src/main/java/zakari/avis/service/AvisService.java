package zakari.avis.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import zakari.avis.entity.Avis;
import zakari.avis.repository.AvisRipository;

@Service
@AllArgsConstructor
public class AvisService {
    private final AvisRipository avisRipository;

    public void creerAvis(Avis avis){
        avisRipository.save(avis);

    }

}
