package cr.melany.pasteleria.controller;
import cr.melany.pasteleria.repository.UsuarioRepository; import cr.melany.pasteleria.service.CarritoService;
import org.springframework.security.core.Authentication; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/pedidos")
public class PedidosController {
 private final UsuarioRepository usuarios; private final CarritoService servicio;
 public PedidosController(UsuarioRepository u,CarritoService s){usuarios=u;servicio=s;}
 @GetMapping("/mis-pedidos") public String pedidos(Authentication a,Model m){var u=usuarios.findByUsername(a.getName()).orElseThrow();m.addAttribute("pedidos",servicio.pedidosDe(u));return "pedidos";}
}
