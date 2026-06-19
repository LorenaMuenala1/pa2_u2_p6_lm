package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "actor")
public class Actor {

    
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "act_id")
    @Id
    private Integer id;

    @Column(name = "act_nombre")
    private String nombre;

    @ManyToMany
    @JoinTable(
        name = "actor_pelicula",
        joinColumns = @JoinColumn(name = "aupe_id_autor"),
        inverseJoinColumns = @JoinColumn(name = "aupe_id_pelicula")
    )
    private List<Pelicula> peliculas;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(List peliculas) {
        this.peliculas = peliculas;
    }


}
