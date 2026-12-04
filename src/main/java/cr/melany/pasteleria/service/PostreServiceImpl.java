package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.Postre;
import cr.melany.pasteleria.repository.PostreRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PostreServiceImpl implements PostreService {

    private final PostreRepository repositorio;

    public PostreServiceImpl(PostreRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Postre> listarTodos() {
        return repositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Postre buscarPorId(Integer id) {
        return repositorio.findById(id).orElseThrow(() -> new IllegalArgumentException("No existe el postre solicitado."));
    }

    @Override
    public Postre guardar(Postre postre) {
        return repositorio.save(postre);
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.delete(buscarPorId(id));
    }
}
