package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.CategoriaPostre;
import java.util.List;

public interface CategoriaPostreService {

    List<CategoriaPostre> listarTodas();

    CategoriaPostre buscarPorId(Integer id);

    CategoriaPostre guardar(CategoriaPostre categoria);

    void eliminar(Integer id);
}
