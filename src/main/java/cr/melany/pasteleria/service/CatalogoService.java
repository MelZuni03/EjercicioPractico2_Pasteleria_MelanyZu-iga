package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.*; import java.math.BigDecimal; import java.util.*;
public interface CatalogoService {
 List<Postre> listarPostres(); List<CategoriaPostre> listarCategorias(); Postre guardarPostre(Postre p);
 void eliminarPostre(Integer id); CategoriaPostre guardarCategoria(CategoriaPostre c); void eliminarCategoria(Integer id);
 List<Postre> porCategoria(Integer id); List<Postre> porPrecio(BigDecimal min,BigDecimal max); List<Object[]> reporteVentas();
}
