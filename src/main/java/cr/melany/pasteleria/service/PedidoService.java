package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.*;
import java.util.*;

public interface PedidoService {

    Pedido confirmarPedido(Usuario usuario, Map<Integer, Integer> cantidades);

    List<Pedido> listarPedidosCliente(Usuario usuario);
}
