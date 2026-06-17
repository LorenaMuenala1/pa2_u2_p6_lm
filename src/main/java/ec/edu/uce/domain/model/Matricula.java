package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "matricula")
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_matricula_generator")
    @SequenceGenerator(name = "seq_matricula_generator", sequenceName = "seq_matricula", allocationSize = 1)
    @Column(name = "mat_id")
    private Long id;

    @Column(name = "mat_numero")
    private String numero;

    @Column(name = "mat_fecha_emision")
    private LocalDate fechaEmision;    

    @Column(name = "mat_fecha_vencimiento")
    private LocalDate fechaVencimiento;  

    @Column(name = "mat_provincia")
    private String provincia;       

    @Column(name = "mat_tipo_vehiculo")
    private String tipoVehiculo;   

    @Column(name = "mat_estado")
    private String estado;  

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "vehiculo_id")
    private Vehiculo vehiculo;

    public Matricula() {
    }

    public Matricula(String numero) {
        this.numero = numero;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public String toString() {
        return "Matricula [id=" + id + ", numero=" + numero + ", fechaEmision=" + fechaEmision + ", fechaVencimiento="
                + fechaVencimiento + ", provincia=" + provincia + ", tipoVehiculo=" + tipoVehiculo + ", estado="
                + estado + ", vehiculo=" + vehiculo + "]";
    }

    
    
}
