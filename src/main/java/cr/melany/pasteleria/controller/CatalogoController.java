package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.domain.Postre;
import cr.melany.pasteleria.service.CatalogoService;
import cr.melany.pasteleria.service.CategoriaPostreService;
import cr.melany.pasteleria.service.PostreService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CatalogoController {

    private final CatalogoService consultas;
    private final PostreService postres;
    private final CategoriaPostreService categorias;

    public CatalogoController(CatalogoService consultas, PostreService postres, CategoriaPostreService categorias) {
        this.consultas = consultas;
        this.postres = postres;
        this.categorias = categorias;
    }

    @GetMapping("/postres/catalogo")
    public String catalogo(Model modelo) {
        modelo.addAttribute("postres", consultas.listarCatalogo());
        return "catalogo";
    }

    @GetMapping("/postres")
    public String listar(Model modelo) {
        modelo.addAttribute("postres", postres.listarTodos());
        return "postres/lista";
    }

    @GetMapping("/postres/nuevo")
    public String nuevo(Model modelo) {
        modelo.addAttribute("postre", new Postre());
        modelo.addAttribute("categorias", categorias.listarTodas());
        return "postres/form";
    }

    @GetMapping("/postres/editar/{id}")
    public String editar(@PathVariable Integer id, Model modelo) {
        modelo.addAttribute("postre", postres.buscarPorId(id));
        modelo.addAttribute("categorias", categorias.listarTodas());
        return "postres/form";
    }

    @PostMapping("/postres/guardar")
    public String guardar(@Valid @ModelAttribute("postre") Postre postre, BindingResult resultado, @RequestParam("categoria.idCategoria") Integer idCategoria, Model modelo, RedirectAttributes redireccion) {
        if (resultado.hasErrors()) {
            modelo.addAttribute("categorias", categorias.listarTodas());
            return "postres/form";
        }
        postre.setCategoria(categorias.buscarPorId(idCategoria));
        postres.guardar(postre);
        redireccion.addFlashAttribute("ok", "Postre guardado correctamente.");
        return "redirect:/postres";
    }

    @PostMapping("/postres/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redireccion) {
        try {
            postres.eliminar(id);
            redireccion.addFlashAttribute("ok", "Postre eliminado correctamente.");
        } catch (Exception error) {
            redireccion.addFlashAttribute("error", "No se puede eliminar el postre porque está asociado a un pedido.");
        }
        return "redirect:/postres";
    }
}
