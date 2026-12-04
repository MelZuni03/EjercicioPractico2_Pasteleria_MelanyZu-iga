package cr.melany.pasteleria.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Integer idDetalle;
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_postre")
    private Postre postre;
    @Column(name = "precio_historico", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioHistorico;
    @Column(nullable = false)
    private int cantidad;

    public Integer getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Integer v) {
        idDetalle = v;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido v) {
        pedido = v;
    }

    public Postre getPostre() {
        return postre;
    }

    public void setPostre(Postre v) {
        postre = v;
    }

    public BigDecimal getPrecioHistorico() {
        return precioHistorico;
    }

    public void setPrecioHistorico(BigDecimal v) {
        precioHistorico = v;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int v) {
        cantidad = v;
    }
}
