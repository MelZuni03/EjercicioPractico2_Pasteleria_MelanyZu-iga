package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.domain.*; import cr.melany.pasteleria.service.CatalogoService;
import jakarta.validation.Valid; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class CatalogoController {
 private final CatalogoService servicio; public CatalogoController(CatalogoService s){servicio=s;}
 @GetMapping("/postres/catalogo") public String catalogo(Model m){m.addAttribute("postres",servicio.listarPostres().stream().filter(Postre::isActivo).toList());return "catalogo";}
 @GetMapping("/postres") public String postres(Model m){m.addAttribute("postres",servicio.listarPostres());return "postres/lista";}
 @GetMapping("/postres/nuevo") public String nuevo(Model m){m.addAttribute("postre",new Postre());m.addAttribute("categorias",servicio.listarCategorias());return "postres/form";}
 @GetMapping("/postres/editar/{id}") public String editar(@PathVariable Integer id,Model m){Postre p=servicio.listarPostres().stream().filter(x->x.getIdPostre().equals(id)).findFirst().orElseThrow();m.addAttribute("postre",p);m.addAttribute("categorias",servicio.listarCategorias());return "postres/form";}
 @PostMapping("/postres/guardar") public String guardar(@Valid @ModelAttribute Postre postre,BindingResult br,Model m,RedirectAttributes ra){
  if(br.hasErrors()){m.addAttribute("categorias",servicio.listarCategorias());return "postres/form";}
  servicio.guardarPostre(postre);ra.addFlashAttribute("ok","Postre guardado correctamente.");return "redirect:/postres";
 }
 @PostMapping("/postres/eliminar/{id}") public String eliminar(@PathVariable Integer id,RedirectAttributes ra){servicio.eliminarPostre(id);ra.addFlashAttribute("ok","Postre eliminado.");return "redirect:/postres";}
 @GetMapping("/categorias") public String categorias(Model m){m.addAttribute("categorias",servicio.listarCategorias());return "categorias/lista";}
 @GetMapping("/categorias/nueva") public String nuevaCategoria(Model m){m.addAttribute("categoria",new CategoriaPostre());return "categorias/form";}
 @GetMapping("/categorias/editar/{id}") public String editarCategoria(@PathVariable Integer id,Model m){m.addAttribute("categoria",servicio.listarCategorias().stream().filter(c->c.getIdCategoria().equals(id)).findFirst().orElseThrow());return "categorias/form";}
 @PostMapping("/categorias/guardar") public String guardarCategoria(@ModelAttribute CategoriaPostre c,RedirectAttributes ra){servicio.guardarCategoria(c);ra.addFlashAttribute("ok","Categoría guardada.");return "redirect:/categorias";}
 @PostMapping("/categorias/eliminar/{id}") public String eliminarCategoria(@PathVariable Integer id,RedirectAttributes ra){servicio.eliminarCategoria(id);ra.addFlashAttribute("ok","Categoría eliminada.");return "redirect:/categorias";}
}
