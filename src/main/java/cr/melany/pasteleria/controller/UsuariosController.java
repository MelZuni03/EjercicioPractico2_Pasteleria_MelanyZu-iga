package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.domain.Usuario; import cr.melany.pasteleria.repository.RolRepository; import cr.melany.pasteleria.service.UsuarioService; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/usuarios") public class UsuariosController {
 private final UsuarioService service;private final RolRepository roles;public UsuariosController(UsuarioService s,RolRepository r){service=s;roles=r;}
 @GetMapping public String listar(Model m){m.addAttribute("usuarios",service.listar());return "usuarios";}
 @GetMapping("/editar/{id}") public String editar(@PathVariable Integer id,Model m){m.addAttribute("usuario",service.buscar(id));m.addAttribute("roles",roles.findAll());return "usuarios-form";}
 @PostMapping("/guardar") public String guardar(@ModelAttribute Usuario form,@RequestParam Integer rolId,RedirectAttributes ra){Usuario actual=service.buscar(form.getIdUsuario());actual.setCorreo(form.getCorreo());actual.getRoles().clear();actual.getRoles().add(roles.findById(rolId).orElseThrow());service.guardar(actual);ra.addFlashAttribute("ok","Usuario actualizado.");return "redirect:/usuarios";}
 @PostMapping("/{id}/estado") public String estado(@PathVariable Integer id,@RequestParam boolean activo,RedirectAttributes ra){service.cambiarEstado(id,activo);ra.addFlashAttribute("ok","Estado actualizado.");return "redirect:/usuarios";}
 @PostMapping("/{id}/eliminar") public String eliminar(@PathVariable Integer id,RedirectAttributes ra){service.eliminar(id);ra.addFlashAttribute("ok","Usuario eliminado.");return "redirect:/usuarios";}
}
