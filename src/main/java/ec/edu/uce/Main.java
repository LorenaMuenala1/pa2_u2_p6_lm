package ec.edu.uce;

import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Profesor;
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
        ProfesorService profesorService;


        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");

            
            // Crear Estudiante
            Profesor profesor = new Profesor();
            profesor.setNombre("Juan");
            profesor.setApellido("Perez");
            profesor.setMateria("Ingles");
            //profesorService.guardar(profesor);

            Profesor profesor1 = new Profesor();
            profesor1.setNombre("Maria");
            profesor1.setApellido("Gomez");
            profesor1.setMateria("Matematicas");
            //profesorService.guardar(profesor1);

            Profesor profesor2 = new Profesor();
            profesor2.setNombre("Carlos");
            profesor2.setApellido("Lopez");
            profesor2.setMateria("Fisica");
            //profesorService.guardar(profesor2);
            System.out.println("Profesores guardados en la base de datos.");
            //Eliminar Profesor
            //profesorService.eliminar(1);
            //System.out.println("Profesor eliminado");

            // Actualizar Profesor
            //Profesor profesorUp = this.profesorService.buscar(2);
            //profesorUp.setNombre("Pedro Actualizado");
            //this.profesorService.actualizar(profesorUp);

            //Buscar Profesor
            System.out.println("Buscando profesor con id 3..." + this.profesorService.buscar(3).getNombre());
            
            return 0;
        }
    }
}