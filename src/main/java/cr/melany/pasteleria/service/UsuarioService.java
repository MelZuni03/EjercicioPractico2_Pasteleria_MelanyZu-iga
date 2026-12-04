package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.Usuario; import java.util.*;
public interface UsuarioService {
 List<Usuario> listar(); Usuario guardar(Usuario u); Usuario buscar(Integer id); void eliminar(Integer id);
 Usuario registrar(Usuario u); boolean activar(String token); void cambiarEstado(Integer id,boolean activo);
}
