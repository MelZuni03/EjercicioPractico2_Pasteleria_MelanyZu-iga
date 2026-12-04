package cr.melany.pasteleria.service;
import cr.melany.pasteleria.domain.*; import cr.melany.pasteleria.repository.*; import java.math.*; import java.time.*; import java.util.*;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class CarritoService {
 private final PostreRepository postres; private final PedidoRepository pedidos;
 @Value("${pasteleria.iva-porcentaje:13}") private BigDecimal iva;
 @Value("${pasteleria.costo-envio:1500}") private BigDecimal costoEnvio;
 public CarritoService(PostreRepository p,PedidoRepository pe){postres=p;pedidos=pe;}
 public BigDecimal impuesto(BigDecimal subtotal){return subtotal.multiply(iva).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);}
 public BigDecimal envio(){return costoEnvio;}
 @Transactional public Pedido confirmar(Usuario usuario,Map<Integer,Integer> carrito){
  if(carrito==null||carrito.isEmpty()) throw new IllegalStateException("El carrito está vacío.");
  Pedido pedido=new Pedido(); pedido.setUsuario(usuario); pedido.setFecha(LocalDateTime.now());
  BigDecimal subtotal=BigDecimal.ZERO;
  for(var linea:carrito.entrySet()){
   Postre p=postres.findById(linea.getKey()).orElseThrow(); int cantidad=linea.getValue();
   if(cantidad<1||p.getExistencias()<cantidad||!p.isActivo()) throw new IllegalStateException("Existencias insuficientes para "+p.getNombre());
   subtotal=subtotal.add(p.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
   DetallePedido d=new DetallePedido();d.setPedido(pedido);d.setPostre(p);d.setCantidad(cantidad);d.setPrecioHistorico(p.getPrecio());pedido.getDetalles().add(d);
   p.setExistencias(p.getExistencias()-cantidad);postres.save(p);
  }
  BigDecimal impuesto=impuesto(subtotal); pedido.setSubtotal(subtotal);pedido.setImpuesto(impuesto);pedido.setEnvio(costoEnvio);pedido.setTotal(subtotal.add(impuesto).add(costoEnvio));
  return pedidos.save(pedido);
 }
 public List<Pedido> pedidosDe(Usuario u){return pedidos.findByUsuarioOrderByFechaDesc(u);}
}
