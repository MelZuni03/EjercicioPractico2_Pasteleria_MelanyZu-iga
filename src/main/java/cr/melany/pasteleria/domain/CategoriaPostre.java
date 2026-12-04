package cr.melany.pasteleria.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.*;

@Entity
@Table(name = "categoria_postre")
public class CategoriaPostre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;
    @NotBlank
    @Size(max = 40)
    @Column(nullable = false, unique = true, length = 40)
    private String nombre;
    @Size(max = 150)
    @Column(length = 150)
    private String descripcion;
    @Column(nullable = false)
    private boolean activo = true;
    @OneToMany(mappedBy = "categoria")
    private List<Postre> postres = new ArrayList<>();

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer v) {
        idCategoria = v;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String v) {
        nombre = v;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String v) {
        descripcion = v;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean v) {
        activo = v;
    }

    public List<Postre> getPostres() {
        return postres;
    }

    public void setPostres(List<Postre> v) {
        postres = v;
    }
}
