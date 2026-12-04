package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.domain.*; import cr.melany.pasteleria.service.CatalogoService; import jakarta.validation.Valid;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller public class CatalogoController {
 private final CatalogoService service; public CatalogoController(CatalogoService s){service=s;}
 @GetMapping("/postres/catalogo") public String catalogo(Model m){m.addAttribute("postres",service.listarCatalogo());return "catalogo";}
 @GetMapping("/postres") public String listar(Model m){m.addAttribute("postres",service.listarPostres());return "postres/lista";}
 @GetMapping("/postres/nuevo") public String nuevo(Model m){m.addAttribute("postre",new Postre());m.addAttribute("categorias",service.listarCategorias());return "postres/form";}
 @GetMapping("/postres/editar/{id}") public String editar(@PathVariable Integer id,Model m){m.addAttribute("postre",service.buscarPostre(id));m.addAttribute("categorias",service.listarCategorias());return "postres/form";}
 @PostMapping("/postres/guardar") public String guardar(@Valid @ModelAttribute Postre postre,BindingResult br,@RequestParam("categoria.idCategoria") Integer idCategoria,Model m,RedirectAttributes ra){if(br.hasErrors()){m.addAttribute("categorias",service.listarCategorias());return "postres/form";}postre.setCategoria(service.buscarCategoria(idCategoria));service.guardarPostre(postre);ra.addFlashAttribute("ok","Postre guardado correctamente.");return "redirect:/postres";}
 @PostMapping("/postres/eliminar/{id}") public String eliminar(@PathVariable Integer id,RedirectAttributes ra){try{service.eliminarPostre(id);ra.addFlashAttribute("ok","Postre eliminado.");}catch(Exception ex){ra.addFlashAttribute("error","No se puede eliminar: el postre tiene detalles de pedidos asociados.");}return "redirect:/postres";}
}
