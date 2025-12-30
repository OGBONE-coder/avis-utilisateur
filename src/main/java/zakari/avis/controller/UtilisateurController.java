package zakari.avis.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import zakari.avis.entity.Utilisateur;
import zakari.avis.service.UtilisateurService;

import java.util.Map;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping( consumes = MediaType.APPLICATION_JSON_VALUE)
public class UtilisateurController {
    private UtilisateurService utilisateurService;

    @PostMapping(path = "/inscription")
    public void inscription(@RequestBody Utilisateur utilisateur){
        log.info("inscription");
        this.utilisateurService.Inscription(utilisateur);
    }

    @PostMapping(path = "/activation")
    public void actication(@RequestBody Map<String,String> activation){
        this.utilisateurService.activation(activation);

    }


}
