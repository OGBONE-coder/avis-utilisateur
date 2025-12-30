package zakari.avis.repository;

import org.springframework.data.repository.CrudRepository;
import zakari.avis.entity.Validation;

import java.util.Optional;

public interface ValidationRepository extends CrudRepository<Validation, Integer> {

    Optional<Validation> findByCode(String  code);
}
