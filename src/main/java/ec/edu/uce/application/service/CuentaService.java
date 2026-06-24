package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaService {

    @Inject
    private CuentaRepository cuentaRepository;

    public void guardar(Cuenta cuenta){
        this.cuentaRepository.crear(cuenta);
    }

     public void crearCuentasIniciales() {

        Cuenta c1 = new Cuenta();
        c1.setNumeroCuenta("111111");
        c1.setPropietario("Juan Perez");
        c1.setSaldo(new BigDecimal("1000.00"));
        this.cuentaRepository.crear(c1);

        Cuenta c2 = new Cuenta();
        c2.setNumeroCuenta("222222");
        c2.setPropietario("Maria Lopez");
        c2.setSaldo(new BigDecimal("500.00"));
        this.cuentaRepository.crear(c2);
    }

    public Cuenta buscarPorId(Integer id) {
        return this.cuentaRepository.buscarPorId(id);
    }

    public void actualizar(Cuenta cuenta) {
        this.cuentaRepository.actualizar(cuenta);
    }

    public Cuenta buscarPorCuenta(String cuenta){
        return this.cuentaRepository.findByNumeroCuenta(cuenta);
    }

}
