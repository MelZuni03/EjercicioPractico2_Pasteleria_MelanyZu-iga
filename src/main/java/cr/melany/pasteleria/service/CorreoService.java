package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.Usuario;

public interface CorreoService {

    void enviarActivacion(Usuario usuario, String token);
}
