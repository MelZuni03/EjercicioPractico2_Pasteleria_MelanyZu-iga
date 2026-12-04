package cr.melany.pasteleria.repository;

import cr.melany.pasteleria.domain.*;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    List<Pedido> findByUsuarioOrderByFechaDesc(Usuario usuario);
}
