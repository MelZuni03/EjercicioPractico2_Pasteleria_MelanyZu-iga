package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.domain.CategoriaPostre; import cr.melany.pasteleria.service.CatalogoService; import jakarta.validation.Valid;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/categorias") public class CategoriasController {
 private final CatalogoService service; public CategoriasController(CatalogoService s){service=s;}
 @GetMapping public String listar(Model m){m.addAttribute("categorias",service.listarCategorias());return "categorias/lista";}
 @GetMapping("/nueva") public String nueva(Model m){m.addAttribute("categoria",new CategoriaPostre());return "categorias/form";}
 @GetMapping("/editar/{id}") public String editar(@PathVariable Integer id,Model m){m.addAttribute("categoria",service.buscarCategoria(id));return "categorias/form";}
 @PostMapping("/guardar") public String guardar(@Valid @ModelAttribute CategoriaPostre c,BindingResult br,Model m,RedirectAttributes ra){if(br.hasErrors())return "categorias/form";service.guardarCategoria(c);ra.addFlashAttribute("ok","Categoría guardada.");return "redirect:/categorias";}
 @PostMapping("/eliminar/{id}") public String eliminar(@PathVariable Integer id,RedirectAttributes ra){try{service.eliminarCategoria(id);ra.addFlashAttribute("ok","Categoría eliminada.");}catch(Exception ex){ra.addFlashAttribute("error","No se puede eliminar una categoría que tiene postres asociados.");}return "redirect:/categorias";}
}
