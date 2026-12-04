package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.*; import cr.melany.pasteleria.repository.*; import java.util.*;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service
public class UsuarioServiceImpl implements UsuarioService {
 private final UsuarioRepository usuarios; private final RolRepository roles; private final PasswordEncoder encoder; private final CorreoService correo;
 public UsuarioServiceImpl(UsuarioRepository u,RolRepository r,PasswordEncoder e,CorreoService c){usuarios=u;roles=r;encoder=e;correo=c;}
 public List<Usuario> listar(){return usuarios.findAll();} public Usuario buscar(Integer id){return usuarios.findById(id).orElseThrow();}
 public Usuario guardar(Usuario u){return usuarios.save(u);} public void eliminar(Integer id){usuarios.deleteById(id);}
 public Usuario registrar(Usuario u){
  if(usuarios.existsByUsername(u.getUsername())||usuarios.existsByCorreo(u.getCorreo())) throw new IllegalArgumentException("El usuario o correo ya existe.");
  u.setPassword(encoder.encode(u.getPassword())); u.setActivo(false); u.setTokenActivacion(UUID.randomUUID().toString().replace("-",""));
  u.getRoles().clear(); u.getRoles().add(roles.findByNombre("CLIENTE").orElseThrow()); Usuario guardado=usuarios.save(u);
  correo.enviarActivacion(guardado); return guardado;
 }
 public boolean activar(String token){return usuarios.findByTokenActivacion(token).map(u->{u.setActivo(true);u.setTokenActivacion(null);usuarios.save(u);return true;}).orElse(false);}
 public void cambiarEstado(Integer id,boolean activo){Usuario u=buscar(id);u.setActivo(activo);usuarios.save(u);}
}
