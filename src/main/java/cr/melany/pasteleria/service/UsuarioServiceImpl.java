package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.*;
import cr.melany.pasteleria.repository.*;
import java.util.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarios;
    private final RolRepository roles;
    private final PasswordEncoder encoder;
    private final CorreoService correo;

    public UsuarioServiceImpl(UsuarioRepository u, RolRepository r, PasswordEncoder e, CorreoService c) {
        usuarios = u;
        roles = r;
        encoder = e;
        correo = c;
    }

    @Transactional(readOnly = true)
    public List<Usuario> listar() {
        return usuarios.findAll();
    }

    @Transactional(readOnly = true)
    public List<Rol> listarRoles() {
        return roles.findAll();
    }

    public void actualizarDatosYRol(Integer id, String correo, Integer idRol) {
        Usuario u = buscar(id);
        u.setCorreo(correo);
        Rol rol = roles.findById(idRol).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado."));
        u.getRoles().clear();
        u.getRoles().add(rol);
        usuarios.save(u);
    }

    @Transactional(readOnly = true)
    public Usuario buscar(Integer id) {
        return usuarios.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));
    }

    @Transactional(readOnly = true)
    public Usuario buscarPorUsername(String username) {
        return usuarios.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));
    }

    public Usuario guardar(Usuario u) {
        return usuarios.save(u);
    }

    public void cambiarEstado(Integer id, boolean activo) {
        Usuario u = buscar(id);
        u.setActivo(activo);
        if (!activo) {
            u.setTokenActivacion(null);
        }
        usuarios.save(u);
    }

    public void eliminar(Integer id) {
        usuarios.delete(buscar(id));
    }

    public Usuario registrar(Usuario u) {
        if (usuarios.findByUsername(u.getUsername()).isPresent()) {
            throw new IllegalArgumentException("El nombre de usuario ya existe.");
        }
        if (usuarios.findByCorreo(u.getCorreo()).isPresent()) {
            throw new IllegalArgumentException("El correo ya está registrado.");
        }
        u.setPassword(encoder.encode(u.getPassword()));
        u.setActivo(false);
        String token = UUID.randomUUID().toString().replace("-", "");
        u.setTokenActivacion(token);
        Rol cliente = roles.findByNombre("CLIENTE").orElseThrow(() -> new IllegalStateException("No existe el rol CLIENTE en SQL."));
        u.getRoles().add(cliente);
        Usuario guardado = usuarios.save(u);
        correo.enviarActivacion(guardado, token);
        return guardado;
    }

    public boolean activar(String token) {
        if (token == null || token.isBlank()) {
            return false;
        }
        return usuarios.findByTokenActivacion(token).map(u -> {
            u.setActivo(true);
            u.setTokenActivacion(null);
            usuarios.save(u);
            return true;
        }).orElse(false);
    }
}
