package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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
        CiudadanoService ciudadanoService;

        @Inject
        EmpleadoService empleadoService;
        

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");


            /*
            
             Ciudadano c3 = new Ciudadano();
            c3.setNombre("Camila");
            c3.setFechaNacimiento(
            LocalDateTime.of(2004, 5, 3, 3, 02));

            Empleado emp2 = new Empleado();
            emp2.setFechaIngreso(LocalDateTime.of(2010, 5, 15, 4, 2));
            emp2.setSalario(2345.45);
            emp2.setCiudadano(c3);
            this.empleadoService.guardar(emp2);

            */

            Ciudadano c3 = new Ciudadano();
            c3.setNombre("NuevoTransaccion");
            c3.setFechaNacimiento(LocalDateTime.of(2001, 6, 3, 3, 02));
            //ciudadanoService.guardar(c3);
            

            Empleado emp2 = new Empleado();
            emp2.setCiudadano(c3);
            emp2.setFechaIngreso(LocalDateTime.of(2011, 5, 1, 2, 2));
            emp2.setSalario(null);
            this.empleadoService.guardar(emp2);

         
            return 0;
        }
    }
}