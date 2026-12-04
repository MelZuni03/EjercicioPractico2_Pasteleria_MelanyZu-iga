package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.Usuario; import java.util.List;
public interface UsuarioService { List<Usuario> listar(); Usuario buscar(Integer id); Usuario guardar(Usuario u); void cambiarEstado(Integer id,boolean activo); void eliminar(Integer id); Usuario registrar(Usuario u); boolean activar(String token); }
