package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.MatriculaService;
import ec.edu.uce.application.service.VehiculoService;
import ec.edu.uce.domain.model.Matricula;
import ec.edu.uce.domain.model.Vehiculo;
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
        private VehiculoService vehiculoService;

        @Inject
        private MatriculaService matriculaService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");

            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setMarca("Mazda");
            vehiculo.setModelo("CX-6");

            Matricula matricula = new Matricula();
            matricula.setNumero("SFG-1544");
            matricula.setProvincia("Pichincha");
            matricula.setTipoVehiculo("Automóvil");
            matricula.setEstado("Activa");
            matricula.setFechaEmision(LocalDate.now());
            matricula.setFechaVencimiento(LocalDate.now().plusYears(1));
            matricula.setVehiculo(vehiculo);
            this.matriculaService.registrarMatricula(matricula);
            vehiculo.setMarca("Wolkswagen");


            

            return 0;
        }
    }
}