package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.CategoriaPostre;
import cr.melany.pasteleria.repository.CategoriaPostreRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CategoriaPostreServiceImpl implements CategoriaPostreService {

    private final CategoriaPostreRepository repositorio;

    public CategoriaPostreServiceImpl(CategoriaPostreRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaPostre> listarTodas() {
        return repositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaPostre buscarPorId(Integer id) {
        return repositorio.findById(id).orElseThrow(() -> new IllegalArgumentException("No existe la categoría solicitada."));
    }

    @Override
    public CategoriaPostre guardar(CategoriaPostre categoria) {
        return repositorio.save(categoria);
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.delete(buscarPorId(id));
    }
}
