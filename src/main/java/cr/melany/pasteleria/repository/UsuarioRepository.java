package cr.melany.pasteleria.repository;
import cr.melany.pasteleria.domain.Usuario; import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario,Integer>{
 Optional<Usuario> findByUsername(String username); Optional<Usuario> findByTokenActivacion(String token);
 boolean existsByUsername(String username); boolean existsByCorreo(String correo);
}
