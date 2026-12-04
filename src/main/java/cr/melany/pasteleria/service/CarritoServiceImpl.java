package cr.melany.pasteleria.service;
import java.math.*; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service;
@Service public class CarritoServiceImpl implements CarritoService {
 @Value("${pasteleria.iva-porcentaje:13}") private BigDecimal iva;
 @Value("${pasteleria.costo-envio:1500}") private BigDecimal costoEnvio;
 public BigDecimal impuesto(BigDecimal subtotal){return subtotal.multiply(iva).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);}
 public BigDecimal envio(){return costoEnvio;}
}
