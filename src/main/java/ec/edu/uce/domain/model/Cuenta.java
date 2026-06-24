package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "cuenta")
public class Cuenta {

    @SequenceGenerator(name = "seq_cuenta_generator", sequenceName = "seq_cuenta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generator")
    @Id
    @Column(name = "cuent_id")
    private Integer id;

    @Column(name = "cuent_numero")
    private String numeroCuenta;

    @Column(name = "cuent_propietario")
    private String propietario;

    @Column(name = "cuent_saldo")
    private BigDecimal saldo;

    @OneToMany(mappedBy = "cuentaOrigen", cascade = CascadeType.ALL, fetch= FetchType.EAGER)
    private List<Transferencia> tranferenciasEnviadas;

    @OneToMany(mappedBy = "cuentaDestino", cascade = CascadeType.ALL, fetch=FetchType.EAGER)
    private List<Transferencia> tranferenciasRecibidas;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    
    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public List<Transferencia> getTranferenciasEnviadas() {
        return tranferenciasEnviadas;
    }

    public void setTranferenciasEnviadas(List<Transferencia> tranferenciasEnviadas) {
        this.tranferenciasEnviadas = tranferenciasEnviadas;
    }

    public List<Transferencia> getTranferenciasRecibidas() {
        return tranferenciasRecibidas;
    }

    public void setTranferenciasRecibidas(List<Transferencia> tranferenciasRecibidas) {
        this.tranferenciasRecibidas = tranferenciasRecibidas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cuenta{");
        sb.append("id=").append(id);
        sb.append(", numeroCuenta=").append(numeroCuenta);
        sb.append(", saldo=").append(saldo);
        sb.append(", tranferenciasEnviadas=").append(tranferenciasEnviadas);
        sb.append(", tranferenciasRecibidas=").append(tranferenciasRecibidas);
        sb.append('}');
        return sb.toString();
    }




}
