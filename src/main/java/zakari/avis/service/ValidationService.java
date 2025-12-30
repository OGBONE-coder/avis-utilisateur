package zakari.avis.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import zakari.avis.entity.Utilisateur;
import zakari.avis.entity.Validation;
import zakari.avis.repository.ValidationRepository;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;

@Service
@AllArgsConstructor
public class ValidationService {
    private final ValidationRepository validationRepository;
    private final NotificationService notificationService;

    public void enregistrerValidation(Utilisateur utilisateur){
        Validation validation = new Validation();
        validation.setUtilisateur(utilisateur);
        Instant creation = Instant.now();
        validation.setCreation(creation);
        Instant expiration = creation.plus(10, ChronoUnit.MINUTES);
        validation.setExpiration(expiration);

        Random random = new Random();
        int randomInteger = random.nextInt(999999);
        String code = String.format("%06d",randomInteger);
        validation.setCode(code);
        this.notificationService.envoyerMail(validation);
        this.validationRepository.save(validation);


    }

    public Validation lireEnFonctionDuCode (String code){
        return this.validationRepository.findByCode(code).orElseThrow(() -> new RuntimeException("code invalide"));

    }

}
