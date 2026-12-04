package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.domain.Usuario;
import cr.melany.pasteleria.service.CarritoService;
import cr.melany.pasteleria.service.PedidoService;
import cr.melany.pasteleria.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final CarritoService carritoService;
    private final UsuarioService usuarios;
    private final PedidoService pedidos;

    public CarritoController(CarritoService carritoService, UsuarioService usuarios, PedidoService pedidos) {
        this.carritoService = carritoService;
        this.usuarios = usuarios;
        this.pedidos = pedidos;
    }

    @SuppressWarnings("unchecked")
    private Map<Integer, Integer> obtenerCarrito(HttpSession sesion) {
        Map<Integer, Integer> carrito = (Map<Integer, Integer>) sesion.getAttribute("carrito");
        if (carrito == null) {
            carrito = new LinkedHashMap<>();
            sesion.setAttribute("carrito", carrito);
        }
        return carrito;
    }

    @PostMapping("/agregar/{id}")
    public String agregar(@PathVariable Integer id, @RequestParam(defaultValue = "1") int cantidad, HttpSession sesion, RedirectAttributes redireccion) {
        try {
            carritoService.agregar(obtenerCarrito(sesion), id, cantidad);
            redireccion.addFlashAttribute("ok", "Producto agregado al carrito.");
        } catch (IllegalArgumentException error) {
            redireccion.addFlashAttribute("error", error.getMessage());
        }
        return "redirect:/postres/catalogo";
    }

    @GetMapping
    public String ver(HttpSession sesion, Model modelo) {
        var lineas = carritoService.construirLineas(obtenerCarrito(sesion));
        BigDecimal subtotal = carritoService.subtotal(lineas);
        BigDecimal impuesto = carritoService.impuesto(subtotal);
        BigDecimal envio = carritoService.envio();
        modelo.addAttribute("lineas", lineas);
        modelo.addAttribute("subtotal", subtotal);
        modelo.addAttribute("impuesto", impuesto);
        modelo.addAttribute("envio", envio);
        modelo.addAttribute("total", subtotal.add(impuesto).add(envio));
        return "carrito";
    }

    @PostMapping("/cantidad/{id}")
    public String cantidad(@PathVariable Integer id, @RequestParam int cantidad, HttpSession sesion, RedirectAttributes redireccion) {
        try {
            carritoService.actualizarCantidad(obtenerCarrito(sesion), id, cantidad);
            redireccion.addFlashAttribute("ok", "Carrito actualizado.");
        } catch (IllegalArgumentException error) {
            redireccion.addFlashAttribute("error", error.getMessage());
        }
        return "redirect:/carrito";
    }

    @PostMapping("/quitar/{id}")
    public String quitar(@PathVariable Integer id, HttpSession sesion, RedirectAttributes redireccion) {
        carritoService.quitar(obtenerCarrito(sesion), id);
        redireccion.addFlashAttribute("ok", "Producto eliminado del carrito.");
        return "redirect:/carrito";
    }

    @PostMapping("/confirmar")
    public String confirmar(HttpSession sesion, Authentication autenticacion, RedirectAttributes redireccion) {
        Usuario usuario = usuarios.buscarPorUsername(autenticacion.getName());
        try {
            var pedido = pedidos.confirmarPedido(usuario, new LinkedHashMap<>(obtenerCarrito(sesion)));
            sesion.removeAttribute("carrito");
            redireccion.addFlashAttribute("ok", "Pedido #" + pedido.getIdPedido() + " creado correctamente.");
            return "redirect:/pedidos/mis-pedidos";
        } catch (Exception error) {
            redireccion.addFlashAttribute("error", error.getMessage());
            return "redirect:/carrito";
        }
    }
}
