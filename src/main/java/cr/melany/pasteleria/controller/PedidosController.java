package cr.melany.pasteleria.controller;

import cr.melany.pasteleria.service.PedidoService;
import cr.melany.pasteleria.service.UsuarioService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PedidosController {

    private final PedidoService pedidos;
    private final UsuarioService usuarios;

    public PedidosController(PedidoService pedidos, UsuarioService usuarios) {
        this.pedidos = pedidos;
        this.usuarios = usuarios;
    }

    @GetMapping("/pedidos/mis-pedidos")
    public String propios(Authentication autenticacion, Model modelo) {
        var usuario = usuarios.buscarPorUsername(autenticacion.getName());
        modelo.addAttribute("pedidos", pedidos.listarPedidosCliente(usuario));
        return "pedidos";
    }
}
