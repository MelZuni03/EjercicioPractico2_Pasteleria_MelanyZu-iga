package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.*; import cr.melany.pasteleria.repository.*; import java.math.BigDecimal; import java.util.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class CatalogoServiceImpl implements CatalogoService {
 private final PostreRepository postres; private final CategoriaPostreRepository categorias;
 public CatalogoServiceImpl(PostreRepository p,CategoriaPostreRepository c){postres=p;categorias=c;}
 public List<Postre> listarPostres(){return postres.findAll();} public List<CategoriaPostre> listarCategorias(){return categorias.findAll();}
 public Postre guardarPostre(Postre p){return postres.save(p);} public void eliminarPostre(Integer id){postres.deleteById(id);}
 public CategoriaPostre guardarCategoria(CategoriaPostre c){return categorias.save(c);} public void eliminarCategoria(Integer id){categorias.deleteById(id);}
 public List<Postre> porCategoria(Integer id){return postres.findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(id);}
 public List<Postre> porPrecio(BigDecimal min,BigDecimal max){return postres.buscarDisponiblesPorPrecio(min,max);}
 public List<Object[]> reporteVentas(){return postres.reporteVentasPorPostre();}
}
