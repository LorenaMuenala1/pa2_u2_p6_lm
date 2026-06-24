package ec.edu.uce;

import java.math.BigDecimal;

import ec.edu.uce.application.service.CuentaService;
import ec.edu.uce.application.service.TransferenciaService;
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

            // cuentaService.crearCuentasIniciales();
  
            //Pruebas 
            /*Cuenta origen = cuentaService.buscarPorCuenta("111111");
            Cuenta destino = cuentaService.buscarPorCuenta("222222");

            System.out.println("=== ANTES DE LA TRANSFERENCIA ===");
            System.out.println(origen);
            System.out.println(destino);

            System.out.println("\n=== DESPUÉS DE LA TRANSFERENCIA ===");
            System.out.println(origen);
            System.out.println(destino);

            */

            Transferencia trans1 = transferenciaService.realizarTransferencia("77777", "222222",
                    new BigDecimal(200.00));

            System.out.println(trans1);

            System.out.println("Transferencia realizada");

            return 0;
        }
    }
}