package cr.melany.pasteleria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @GetMapping({"/", "/index"})
    public String inicio() {
        return "index";
    }

    @GetMapping("/acceso_denegado")
    public String denegado() {
        return "denegado";
    }
}
