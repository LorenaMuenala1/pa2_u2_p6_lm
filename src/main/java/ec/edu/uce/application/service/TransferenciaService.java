package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;

    @Inject
    private CuentaService cuentaService;

    public Transferencia realizarTransferencia(String numCuentaOrigen, String numCuentaDestino, BigDecimal monto) {

        Cuenta origen = cuentaService.buscarPorCuenta(numCuentaOrigen);
        Cuenta destino = cuentaService.buscarPorCuenta(numCuentaDestino);

        if (origen == null || destino == null) {
            throw new RuntimeException("Cuenta no encontrada");
        }

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El valor a transferir debe ser mayor a 0");
        }

        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        cuentaService.actualizar(origen);
        cuentaService.actualizar(destino);

        Transferencia t = new Transferencia();
        t.setMonto(monto);
        t.setFecha(LocalDate.now());
        t.setCuentaOrigen(origen);
        t.setCuentaDestino(destino);

        transferenciaRepository.crear(t);

        return t;
    }

}
