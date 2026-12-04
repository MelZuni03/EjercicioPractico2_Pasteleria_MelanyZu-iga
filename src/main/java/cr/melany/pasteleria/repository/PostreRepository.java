package cr.melany.pasteleria.repository;

import cr.melany.pasteleria.domain.Postre;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PostreRepository extends JpaRepository<Postre, Integer> {

    List<Postre> findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(Integer idCategoria);

    List<Postre> findByActivoTrueOrderByNombreAsc();

    @Query("select p from Postre p where p.existencias > 0 and p.precio between :minimo and :maximo and p.activo=true order by p.precio")
    List<Postre> buscarDisponiblesPorPrecio(@Param("minimo") BigDecimal minimo, @Param("maximo") BigDecimal maximo);

    @Query(value = "SELECT p.nombre, COALESCE(v.unidades_vendidas,0) AS unidades_vendidas, COALESCE(v.monto_total,0) AS monto_total FROM postre p LEFT JOIN (SELECT dp.id_postre, SUM(dp.cantidad) AS unidades_vendidas, SUM(dp.cantidad * dp.precio_historico) AS monto_total FROM detalle_pedido dp INNER JOIN pedido pe ON pe.id_pedido=dp.id_pedido WHERE pe.estado <> 'Anulado' GROUP BY dp.id_postre) v ON v.id_postre=p.id_postre ORDER BY p.nombre", nativeQuery = true)
    List<Object[]> reporteVentasPorPostre();
}
