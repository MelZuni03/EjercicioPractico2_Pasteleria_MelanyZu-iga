package cr.melany.pasteleria.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "parametro")
public class Parametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parametro")
    private Integer idParametro;
    @Column(nullable = false, unique = true, length = 40)
    private String clave;
    @Column(nullable = false, length = 60)
    private String valor;
    @Column(length = 120)
    private String descripcion;

    public Integer getIdParametro() {
        return idParametro;
    }

    public void setIdParametro(Integer v) {
        idParametro = v;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String v) {
        clave = v;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String v) {
        valor = v;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String v) {
        descripcion = v;
    }
}
