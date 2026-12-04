package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.Postre;
import java.util.List;

public interface PostreService {

    List<Postre> listarTodos();

    Postre buscarPorId(Integer id);

    Postre guardar(Postre postre);

    void eliminar(Integer id);
}
