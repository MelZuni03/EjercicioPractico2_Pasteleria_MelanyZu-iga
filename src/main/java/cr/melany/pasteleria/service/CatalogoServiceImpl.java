package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.*;
import cr.melany.pasteleria.repository.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CatalogoServiceImpl implements CatalogoService {

    private final PostreRepository postres;
    private final CategoriaPostreRepository categorias;

    public CatalogoServiceImpl(PostreRepository p, CategoriaPostreRepository c) {
        postres = p;
        categorias = c;
    }

    @Transactional(readOnly = true)
    public List<Postre> listarPostres() {
        return postres.findAll();
    }

    @Transactional(readOnly = true)
    public List<Postre> listarCatalogo() {
        return postres.findByActivoTrueOrderByNombreAsc();
    }

    @Transactional(readOnly = true)
    public Postre buscarPostre(Integer id) {
        return postres.findById(id).orElseThrow(() -> new IllegalArgumentException("Postre no encontrado."));
    }

    public Postre guardarPostre(Postre p) {
        return postres.save(p);
    }

    public void eliminarPostre(Integer id) {
        postres.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<CategoriaPostre> listarCategorias() {
        return categorias.findAll();
    }

    @Transactional(readOnly = true)
    public CategoriaPostre buscarCategoria(Integer id) {
        return categorias.findById(id).orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada."));
    }

    public CategoriaPostre guardarCategoria(CategoriaPostre c) {
        return categorias.save(c);
    }

    public void eliminarCategoria(Integer id) {
        categorias.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Postre> postresActivosPorCategoria(Integer id) {
        return postres.findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(id);
    }

    @Transactional(readOnly = true)
    public List<Postre> disponiblesPorRango(BigDecimal min, BigDecimal max) {
        if (min.compareTo(max) > 0) {
            throw new IllegalArgumentException("El mínimo no puede superar el máximo.");
        }
        return postres.buscarDisponiblesPorPrecio(min, max);
    }

    @Transactional(readOnly = true)
    public List<Object[]> reporteVentas() {
        return postres.reporteVentasPorPostre();
    }
}
