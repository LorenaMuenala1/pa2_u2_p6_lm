package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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
        EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");

            // Crear Estudiante
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Sami");
            estudiante.setApellido("Lopez");
            estudiante.setFechaNacimiento(java.time.LocalDate.of(2002, 9, 2));
            estudiante.setGenero("Femenino");
            estudianteService.guardar(estudiante);

            Estudiante estudiante2 = new Estudiante();
            estudiante2.setNombre("Carla");
            estudiante2.setApellido("Perez");
            estudiante2.setFechaNacimiento(java.time.LocalDate.of(2006, 3, 1));
            estudiante2.setGenero("Masculino");
            estudianteService.guardar(estudiante2);

            //Emininar Estudiante
            estudianteService.eliminar(1);
            System.out.println("Estudiante eliminado");

            // Actualizar Estudiante
            Estudiante estudianteUp = this.estudianteService.buscar(2);
            estudianteUp.setNombre("Vale Update");
            this.estudianteService.actualizar(estudianteUp);

            //Buscar Estudiante
            System.out.println("Buscando estudiante con id 2..." + this.estudianteService.buscar(2).getNombre());
            return 0;
        }
    }
}