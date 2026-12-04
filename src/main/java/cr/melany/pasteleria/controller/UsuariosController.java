package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.domain.Usuario; import cr.melany.pasteleria.repository.RolRepository; import cr.melany.pasteleria.service.UsuarioService;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/usuarios")
public class UsuariosController {
 private final UsuarioService servicio; private final RolRepository roles;
 public UsuariosController(UsuarioService s,RolRepository r){servicio=s;roles=r;}
 @GetMapping public String lista(Model m){m.addAttribute("usuarios",servicio.listar());return "usuarios";}
 @GetMapping("/editar/{id}") public String editar(@PathVariable Integer id,Model m){m.addAttribute("usuario",servicio.buscar(id));m.addAttribute("roles",roles.findAll());return "usuarios-form";}
 @PostMapping("/guardar") public String guardar(@ModelAttribute Usuario usuario,@RequestParam Integer rolId,RedirectAttributes ra){var rol=roles.findById(rolId).orElseThrow();var actual=servicio.buscar(usuario.getIdUsuario());actual.setCorreo(usuario.getCorreo());actual.getRoles().clear();actual.getRoles().add(rol);servicio.guardar(actual);ra.addFlashAttribute("ok","Usuario actualizado y rol asignado.");return "redirect:/usuarios";}
 @PostMapping("/{id}/estado") public String estado(@PathVariable Integer id,@RequestParam boolean activo,RedirectAttributes ra){servicio.cambiarEstado(id,activo);ra.addFlashAttribute("ok","Estado actualizado.");return "redirect:/usuarios";}
 @PostMapping("/{id}/eliminar") public String eliminar(@PathVariable Integer id,RedirectAttributes ra){servicio.eliminar(id);ra.addFlashAttribute("ok","Usuario eliminado.");return "redirect:/usuarios";}
}
