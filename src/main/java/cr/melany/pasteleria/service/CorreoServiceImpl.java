package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoServiceImpl implements CorreoService {

    private final JavaMailSender mail;
    @Value("${spring.mail.username:}")
    private String remitente;
    @Value("${app.base-url:http://localhost:8087}")
    private String baseUrl;

    public CorreoServiceImpl(JavaMailSender mail) {
        this.mail = mail;
    }

    public void enviarActivacion(Usuario u, String token) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(u.getCorreo());
        if (remitente != null && !remitente.isBlank()) {
            mensaje.setFrom(remitente);
        }
        mensaje.setSubject("Activa tu cuenta - Dulce Antojo");
        mensaje.setText("Hola " + u.getNombre() + ", para activar tu cuenta abre este enlace: " + baseUrl + "/registro/activar?token=" + token);
        mail.send(mensaje);
    }
}
