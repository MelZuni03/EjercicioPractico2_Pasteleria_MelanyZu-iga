package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.service.CatalogoService; import java.math.BigDecimal;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/consultas")
public class ConsultasController {
 private final CatalogoService servicio; public ConsultasController(CatalogoService s){servicio=s;}
 @GetMapping("/postres") public String consultas(Model m){m.addAttribute("categorias",servicio.listarCategorias());return "consultas";}
 @GetMapping("/categoria") public String porCategoria(@RequestParam Integer categoria,Model m){m.addAttribute("categorias",servicio.listarCategorias());m.addAttribute("resultadoCategoria",servicio.porCategoria(categoria));return "consultas";}
 @GetMapping("/precio") public String porPrecio(@RequestParam BigDecimal minimo,@RequestParam BigDecimal maximo,Model m){m.addAttribute("categorias",servicio.listarCategorias());m.addAttribute("resultadoPrecio",servicio.porPrecio(minimo,maximo));return "consultas";}
 @GetMapping("/reporte") public String reporte(Model m){m.addAttribute("reporte",servicio.reporteVentas());return "reporte";}
}
