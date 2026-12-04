package cr.melany.pasteleria.controller;
import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.*;
@Controller public class InicioController {
 @GetMapping({"/","/index"}) public String inicio(){return "index";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/acceso_denegado") public String denegado(){return "denegado";}
}
