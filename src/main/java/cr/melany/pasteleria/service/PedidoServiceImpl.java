package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.*;
import cr.melany.pasteleria.repository.*;
import java.math.*;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PostreRepository postres;
    private final PedidoRepository pedidos;
    @Value("${pasteleria.iva-porcentaje:13}")
    private BigDecimal porcentajeIva;
    @Value("${pasteleria.costo-envio:1500}")
    private BigDecimal costoEnvio;

    public PedidoServiceImpl(PostreRepository p, PedidoRepository pe) {
        postres = p;
        pedidos = pe;
    }

    @Transactional
    public Pedido confirmarPedido(Usuario usuario, Map<Integer, Integer> cantidades) {
        if (cantidades == null || cantidades.isEmpty()) {
            throw new IllegalStateException("El carrito está vacío.");
        }
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setFecha(LocalDateTime.now());
        BigDecimal subtotal = BigDecimal.ZERO;
        for (var linea : cantidades.entrySet()) {
            int cantidad = linea.getValue();
            Postre p = postres.findById(linea.getKey()).orElseThrow(() -> new IllegalStateException("Un postre del carrito ya no existe."));
            if (cantidad < 1 || !p.isActivo() || p.getExistencias() < cantidad) {
                throw new IllegalStateException("Existencias insuficientes para " + p.getNombre());
            }
            subtotal = subtotal.add(p.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setPostre(p);
            detalle.setCantidad(cantidad);
            detalle.setPrecioHistorico(p.getPrecio());
            pedido.getDetalles().add(detalle);
            p.setExistencias(p.getExistencias() - cantidad);
            postres.save(p);
        }
        BigDecimal impuesto = subtotal.multiply(porcentajeIva).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        pedido.setSubtotal(subtotal);
        pedido.setImpuesto(impuesto);
        pedido.setEnvio(costoEnvio);
        pedido.setTotal(subtotal.add(impuesto).add(costoEnvio));
        pedido.setEstado("Activo");
        return pedidos.save(pedido);
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPedidosCliente(Usuario u) {
        return pedidos.findByUsuarioOrderByFechaDesc(u);
    }
}
