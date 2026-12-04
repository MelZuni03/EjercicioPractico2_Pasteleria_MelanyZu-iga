package cr.melany.pasteleria.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface CarritoService {

    void agregar(Map<Integer, Integer> carrito, Integer idPostre, int cantidad);

    void actualizarCantidad(Map<Integer, Integer> carrito, Integer idPostre, int cantidad);

    void quitar(Map<Integer, Integer> carrito, Integer idPostre);

    List<Map<String, Object>> construirLineas(Map<Integer, Integer> carrito);

    BigDecimal subtotal(List<Map<String, Object>> lineas);

    BigDecimal impuesto(BigDecimal subtotal);

    BigDecimal envio();
}
