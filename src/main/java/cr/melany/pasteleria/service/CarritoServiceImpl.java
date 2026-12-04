package cr.melany.pasteleria.service;

import cr.melany.pasteleria.domain.Postre;
import cr.melany.pasteleria.repository.PostreRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CarritoServiceImpl implements CarritoService {

    private final PostreRepository postres;
    @Value("${pasteleria.iva-porcentaje:13}")
    private BigDecimal iva;
    @Value("${pasteleria.costo-envio:1500}")
    private BigDecimal costoEnvio;

    public CarritoServiceImpl(PostreRepository postres) {
        this.postres = postres;
    }

    @Override
    public void agregar(Map<Integer, Integer> carrito, Integer idPostre, int cantidad) {
        if (cantidad < 1) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        Postre postre = obtenerPostre(idPostre);
        int nueva = carrito.getOrDefault(idPostre, 0) + cantidad;
        validarDisponibilidad(postre, nueva);
        carrito.put(idPostre, nueva);
    }

    @Override
    public void actualizarCantidad(Map<Integer, Integer> carrito, Integer idPostre, int cantidad) {
        if (cantidad <= 0) {
            carrito.remove(idPostre);
            return;
        }
        Postre postre = obtenerPostre(idPostre);
        validarDisponibilidad(postre, cantidad);
        carrito.put(idPostre, cantidad);
    }

    @Override
    public void quitar(Map<Integer, Integer> carrito, Integer idPostre) {
        carrito.remove(idPostre);
    }

    @Override
    public List<Map<String, Object>> construirLineas(Map<Integer, Integer> carrito) {
        List<Map<String, Object>> lineas = new ArrayList<>();
        for (var entrada : carrito.entrySet()) {
            Postre postre = postres.findById(entrada.getKey()).orElse(null);
            if (postre == null) {
                continue;
            }
            BigDecimal totalLinea = postre.getPrecio().multiply(BigDecimal.valueOf(entrada.getValue()));
            Map<String, Object> linea = new LinkedHashMap<>();
            linea.put("postre", postre);
            linea.put("cantidad", entrada.getValue());
            linea.put("total", totalLinea);
            lineas.add(linea);
        }
        return lineas;
    }

    @Override
    public BigDecimal subtotal(List<Map<String, Object>> lineas) {
        return lineas.stream().map(linea -> (BigDecimal) linea.get("total")).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal impuesto(BigDecimal subtotal) {
        return subtotal.multiply(iva).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal envio() {
        return costoEnvio;
    }

    private Postre obtenerPostre(Integer id) {
        return postres.findById(id).orElseThrow(() -> new IllegalArgumentException("El postre seleccionado ya no existe."));
    }

    private void validarDisponibilidad(Postre postre, int cantidad) {
        if (!postre.isActivo() || cantidad > postre.getExistencias()) {
            throw new IllegalArgumentException("No hay existencias suficientes para " + postre.getNombre() + ".");
        }
    }
}
