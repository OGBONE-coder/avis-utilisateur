package zakari.avis.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import zakari.avis.entity.Avis;
import zakari.avis.service.AvisService;

@RestController
@RequestMapping("/avis")
@AllArgsConstructor
public class AvisController {
    private final AvisService avisService;


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping()
    public void creerAvis(@RequestBody Avis avis){
        avisService.creerAvis(avis);
    }

}
