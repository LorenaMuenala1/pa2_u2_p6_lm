package ec.edu.uce;

import java.util.List;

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

            
            System.out.println("Profesores en servicio activo y mejores pagados: ");
            this.profesorService.obtenerMejoresPagados().forEach(System.out::println);

            System.out.println("Todos los profesores: ");
            this.profesorService.obtenerTodos().forEach(System.out::println);

            System.out.println("Profesores con inicial C: ");
            this.profesorService.obtenerPorInicial("C").forEach(System.out::println);
            
            System.out.println("Profesor más joven: ");
            System.out.println(this.profesorService.obtenerMasJoven());

            System.out.println("Profesores mayores de 30 años y materia Matemáticas: ");
            this.profesorService.obtenerPorEdadMateria( 30, "Matematicas").forEach(System.out::println);
            return 0;
        }
    }
}