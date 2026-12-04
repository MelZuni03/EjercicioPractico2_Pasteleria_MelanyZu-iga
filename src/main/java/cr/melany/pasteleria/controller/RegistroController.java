package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.domain.Usuario; import cr.melany.pasteleria.service.UsuarioService;
import jakarta.validation.Valid; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/registro")
public class RegistroController {
 private final UsuarioService servicio; public RegistroController(UsuarioService s){servicio=s;}
 @GetMapping public String formulario(Model m){m.addAttribute("usuario",new Usuario());return "registro";}
 @PostMapping public String registrar(@Valid @ModelAttribute Usuario usuario,BindingResult br,RedirectAttributes ra){
  if(br.hasErrors()) return "registro";
  try{servicio.registrar(usuario);ra.addFlashAttribute("ok","Registro creado. Revisa tu correo para activar la cuenta.");}
  catch(Exception ex){ra.addFlashAttribute("error","No se pudo registrar: "+ex.getMessage());return "redirect:/registro";}
  return "redirect:/login";
 }
 @GetMapping("/activar") public String activar(@RequestParam String token,RedirectAttributes ra){boolean activa=servicio.activar(token);ra.addFlashAttribute(activa?"ok":"error",activa?"Cuenta activada.":"Token inválido.");return "redirect:/login";}
}
