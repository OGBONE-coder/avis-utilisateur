package zakari.avis.service;


import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import zakari.avis.entity.Role;
import zakari.avis.entity.Utilisateur;
import zakari.avis.entity.Validation;
import zakari.avis.enums.TypeDeRole;
import zakari.avis.repository.UtilsateurRepository;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UtilisateurService {
    private UtilsateurRepository utilisateurRepository;
    private PasswordEncoder passwordEncoder;
    private ValidationService validationService;

    public void Inscription(Utilisateur utilisateur){
        if(!utilisateur.getEmail().contains("@")){
            throw new IllegalArgumentException("Email invalide");
        }
        if (!utilisateur.getEmail().contains(".")){
            throw new IllegalArgumentException("Email invalide");
        }
        Optional<Utilisateur> optionalUtilisateur = this.utilisateurRepository.findByEmail(utilisateur.getEmail());
        if(optionalUtilisateur.isPresent()){
            throw new RuntimeException("votre email est déjà utiliser") ;
        }
        String encodedPassword = passwordEncoder.encode(utilisateur.getMdp());
        utilisateur.setMdp(encodedPassword);
        Role roleUtilisateur = new Role();
        roleUtilisateur.setLibelle(TypeDeRole.UTILSATEUR);
        utilisateur.setRole(roleUtilisateur);
         utilisateur = this.utilisateurRepository.save(utilisateur);
         validationService.enregistrerValidation(utilisateur);
    }

    public void activation(Map<String, String> activation) {
        Validation validation= this.validationService.lireEnFonctionDuCode(activation.get("code"));
        if (Instant.now().isAfter(validation.getExpiration())){
            throw new RuntimeException("votre code a expiré");
        }
        Utilisateur utilisateurActiver = this.utilisateurRepository.findById(validation.getUtilisateur().getId()).orElseThrow(()->new RuntimeException("utilisateur inexistant"));
        utilisateurActiver.setActif(true);
        this.utilisateurRepository.save(utilisateurActiver);
        }
}
