package cr.melany.pasteleria.repository;

import cr.melany.pasteleria.domain.CategoriaPostre;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaPostreRepository extends JpaRepository<CategoriaPostre, Integer> {

    Optional<CategoriaPostre> findByNombre(String nombre);
}
