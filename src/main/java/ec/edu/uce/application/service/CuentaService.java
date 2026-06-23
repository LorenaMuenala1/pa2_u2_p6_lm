package ec.edu.uce.application.service;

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

    public void crear (Cuenta cuenta){
        this.cuentaRepository.crear(cuenta);
    }


}
