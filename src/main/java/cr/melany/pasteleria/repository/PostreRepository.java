package cr.melany.pasteleria.repository;
import cr.melany.pasteleria.domain.Postre; import java.math.BigDecimal; import java.util.*;
import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param;
public interface PostreRepository extends JpaRepository<Postre,Integer>{
 List<Postre> findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(Integer idCategoria);
 @Query("select p from Postre p where p.activo=true and p.existencias>0 and p.precio between :minimo and :maximo order by p.precio")
 List<Postre> buscarDisponiblesPorPrecio(@Param("minimo") BigDecimal minimo,@Param("maximo") BigDecimal maximo);
 @Query(value="SELECT p.nombre AS nombre, COALESCE(SUM(dp.cantidad),0) AS unidades, COALESCE(SUM(dp.cantidad*dp.precio_historico),0) AS monto FROM postre p JOIN detalle_pedido dp ON dp.id_postre=p.id_postre JOIN pedido pe ON pe.id_pedido=dp.id_pedido WHERE pe.estado <> 'Anulado' GROUP BY p.id_postre,p.nombre ORDER BY monto DESC",nativeQuery=true)
 List<Object[]> reporteVentasPorPostre();
}
