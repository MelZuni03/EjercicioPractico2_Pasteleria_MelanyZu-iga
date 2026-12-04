package cr.melany.pasteleria.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "rol")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Integer idRol;
    @Column(nullable = false, unique = true, length = 25)
    private String nombre;

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer v) {
        idRol = v;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String v) {
        nombre = v;
    }
}
