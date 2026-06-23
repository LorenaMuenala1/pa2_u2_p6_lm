package ec.edu.uce;

import java.math.BigDecimal;
import java.time.LocalDate;
import ec.edu.uce.application.service.CuentaService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.model.Transferencia;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private TransferenciaService transferenciaService;

        @Inject
        private CuentaService cuentaService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");


            Cuenta cuentaOrigen = new Cuenta();
            cuentaOrigen.setNumeroCuenta("PI-1234");

            Cuenta cuentaDestino = new Cuenta();
            cuentaDestino.setNumeroCuenta("PI-0987");

            cuentaService.crear(cuentaOrigen);
            cuentaService.crear(cuentaDestino);

        
            Transferencia t = new Transferencia();
            t.setMonto(new BigDecimal("1500.00"));
            t.setFecha(LocalDate.now());
            t.setCuentaOrigen(cuentaOrigen);
            t.setCuentaDestino(cuentaDestino);
            transferenciaService.crear(t);

            System.out.println(t);

            System.out.println("Transferencia realizada");

            return 0;
        }
    }
}