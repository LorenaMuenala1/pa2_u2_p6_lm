package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import static jakarta.persistence.GenerationType.SEQUENCE;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")

public class Vehiculo {
    @Id
    @GeneratedValue(strategy = SEQUENCE, generator = "seq_vehiculo_generator")
    @SequenceGenerator(name = "seq_vehiculo_generator", sequenceName = "seq_vehiculo", allocationSize = 1)
    @Column(name = "veh_id")
    private Integer id;

    @Column(name = "veh_marca")
    private String marca;

    @Column(name = "veh_modelo")
    private String modelo;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public Integer getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

  


}
