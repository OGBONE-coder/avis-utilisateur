package zakari.avis.repository;

import org.springframework.data.repository.CrudRepository;
import zakari.avis.entity.Utilisateur;

import java.util.Optional;

public interface UtilsateurRepository extends CrudRepository<Utilisateur, Integer>{
    Optional<Utilisateur> findByEmail(String email);
}
