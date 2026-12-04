package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.Usuario; import org.springframework.beans.factory.annotation.Value; import org.springframework.mail.SimpleMailMessage; import org.springframework.mail.javamail.JavaMailSender; import org.springframework.stereotype.Service;
@Service
public class CorreoService {
 private final JavaMailSender mail; @Value("${app.base-url:http://localhost:8087}") private String baseUrl;
 public CorreoService(JavaMailSender mail){this.mail=mail;}
 public void enviarActivacion(Usuario u){
  SimpleMailMessage m=new SimpleMailMessage(); m.setTo(u.getCorreo()); m.setSubject("Activa tu cuenta - Dulce Antojo");
  m.setText("Hola "+u.getNombre()+", activa tu cuenta en el siguiente enlace: "+baseUrl+"/registro/activar?token="+u.getTokenActivacion());
  mail.send(m);
 }
}
