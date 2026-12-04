package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuariosController {
    private final UsuarioService servicio;

    public UsuariosController(UsuarioService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String listar(Model modelo) {
        modelo.addAttribute("usuarios", servicio.listar());
        return "usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model modelo) {
        modelo.addAttribute("usuario", servicio.buscar(id));
        modelo.addAttribute("roles", servicio.listarRoles());
        return "usuarios-form";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam Integer idUsuario,
                          @RequestParam String correo,
                          @RequestParam Integer rolId,
                          RedirectAttributes redireccion) {
        servicio.actualizarDatosYRol(idUsuario, correo, rolId);
        redireccion.addFlashAttribute("ok", "Usuario actualizado correctamente.");
        return "redirect:/usuarios";
    }

    @PostMapping("/{id}/estado")
    public String estado(@PathVariable Integer id, @RequestParam boolean activo,
                         RedirectAttributes redireccion) {
        servicio.cambiarEstado(id, activo);
        redireccion.addFlashAttribute("ok", "Estado actualizado.");
        return "redirect:/usuarios";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redireccion) {
        try {
            servicio.eliminar(id);
            redireccion.addFlashAttribute("ok", "Usuario eliminado.");
        } catch (Exception error) {
            redireccion.addFlashAttribute("error", "No se puede eliminar el usuario porque tiene pedidos asociados.");
        }
        return "redirect:/usuarios";
    }
}
