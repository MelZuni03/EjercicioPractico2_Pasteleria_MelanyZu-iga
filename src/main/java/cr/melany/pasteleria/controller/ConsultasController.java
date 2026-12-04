package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.service.CatalogoService;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/consultas")
public class ConsultasController {

    private final CatalogoService service;

    public ConsultasController(CatalogoService s) {
        service = s;
    }

    @GetMapping("/postres")
    public String consultas(Model m) {
        m.addAttribute("categorias", service.listarCategorias());
        return "consultas";
    }

    @GetMapping("/categoria")
    public String porCategoria(@RequestParam Integer categoria, Model m) {
        m.addAttribute("categorias", service.listarCategorias());
        m.addAttribute("resultadoCategoria", service.postresActivosPorCategoria(categoria));
        m.addAttribute("categoriaSeleccionada", categoria);
        return "consultas";
    }

    @GetMapping("/precio")
    public String porPrecio(@RequestParam BigDecimal minimo, @RequestParam BigDecimal maximo, Model m) {
        m.addAttribute("categorias", service.listarCategorias());
        m.addAttribute("resultadoPrecio", service.disponiblesPorRango(minimo, maximo));
        return "consultas";
    }

    @GetMapping("/reporte")
    public String reporte(Model m) {
        m.addAttribute("reporte", service.reporteVentas());
        return "reporte";
    }
}
