package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.Usuario;
import java.util.List;
import cr.melany.pasteleria.domain.Rol;

public interface UsuarioService {

    List<Usuario> listar();

    List<Rol> listarRoles();

    void actualizarDatosYRol(Integer id, String correo, Integer idRol);

    Usuario buscar(Integer id);

    Usuario buscarPorUsername(String username);

    Usuario guardar(Usuario u);

    void cambiarEstado(Integer id, boolean activo);

    void eliminar(Integer id);

    Usuario registrar(Usuario u);

    boolean activar(String token);
}
