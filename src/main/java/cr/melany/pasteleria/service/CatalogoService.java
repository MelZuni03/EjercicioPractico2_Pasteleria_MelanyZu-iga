package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.*;
import java.math.BigDecimal;
import java.util.List;

public interface CatalogoService {

    List<Postre> listarPostres();

    List<Postre> listarCatalogo();

    Postre buscarPostre(Integer id);

    Postre guardarPostre(Postre p);

    void eliminarPostre(Integer id);

    List<CategoriaPostre> listarCategorias();

    CategoriaPostre buscarCategoria(Integer id);

    CategoriaPostre guardarCategoria(CategoriaPostre c);

    void eliminarCategoria(Integer id);

    List<Postre> postresActivosPorCategoria(Integer id);

    List<Postre> disponiblesPorRango(BigDecimal min, BigDecimal max);

    List<Object[]> reporteVentas();
}
