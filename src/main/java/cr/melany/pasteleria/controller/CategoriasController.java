package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.domain.CategoriaPostre;
import cr.melany.pasteleria.service.CategoriaPostreService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriasController {

    private final CategoriaPostreService servicio;

    public CategoriasController(CategoriaPostreService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String listar(Model modelo) {
        modelo.addAttribute("categorias", servicio.listarTodas());
        return "categorias/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model modelo) {
        modelo.addAttribute("categoria", new CategoriaPostre());
        return "categorias/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model modelo) {
        modelo.addAttribute("categoria", servicio.buscarPorId(id));
        return "categorias/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("categoria") CategoriaPostre categoria, BindingResult resultado, RedirectAttributes redireccion) {
        if (resultado.hasErrors()) {
            return "categorias/form";
        }
        servicio.guardar(categoria);
        redireccion.addFlashAttribute("ok", "Categoría guardada correctamente.");
        return "redirect:/categorias";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redireccion) {
        try {
            servicio.eliminar(id);
            redireccion.addFlashAttribute("ok", "Categoría eliminada correctamente.");
        } catch (Exception error) {
            redireccion.addFlashAttribute("error", "No se puede eliminar una categoría que tiene postres asociados.");
        }
        return "redirect:/categorias";
    }
}
