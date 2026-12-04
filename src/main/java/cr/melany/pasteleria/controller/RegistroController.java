package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.domain.Usuario;
import cr.melany.pasteleria.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final UsuarioService service;

    public RegistroController(UsuarioService s) {
        service = s;
    }

    @GetMapping
    public String formulario(Model m) {
        m.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping
    public String registrar(@Valid @ModelAttribute Usuario usuario, BindingResult br, Model m, RedirectAttributes ra) {
        if (br.hasErrors()) {
            return "registro";
        }
        try {
            service.registrar(usuario);
            ra.addFlashAttribute("ok", "Registro recibido. Revisa tu correo para activar la cuenta.");
            return "redirect:/login";
        } catch (Exception e) {
            m.addAttribute("error", e.getMessage());
            return "registro";
        }
    }

    @GetMapping("/activar")
    public String activar(@RequestParam String token, RedirectAttributes ra) {
        boolean activa = service.activar(token);
        ra.addFlashAttribute(activa ? "ok" : "error", activa ? "Cuenta activada correctamente." : "El enlace de activación no es válido o ya fue utilizado.");
        return "redirect:/login";
    }
}
