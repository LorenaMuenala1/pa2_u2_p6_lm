package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "transferencia")
public class Transferencia {

    @SequenceGenerator(name = "seq_transferencia_generator", sequenceName = "seq_transferencia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_transferencia_generator")
    @Id
    @Column(name = "trans_id")
    private Integer id;

    @Column(name = "trans_monto")
    private BigDecimal monto;

    @Column(name = "trans_fecha")
    private LocalDate fecha;

    @ManyToOne()
    @JoinColumn(name = "id_cuenta_origen")
    private Cuenta cuentaOrigen;

    @ManyToOne()
    @JoinColumn(name = "id_cuenta_destino")
    private Cuenta cuentaDestino;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Cuenta getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(Cuenta cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public Cuenta getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(Cuenta cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

   @Override
public String toString() {
    return "Transferencia{" +
            "id=" + id +
            ", monto=" + monto +
            ", fecha=" + fecha +
            ", cuentaOrigen=" + cuentaOrigen.getNumeroCuenta() +
            ", cuentaDestino=" + cuentaDestino.getNumeroCuenta() +
            '}';
}

    
}
