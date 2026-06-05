package ec.edu.uce;

import ec.edu.uce.application.service.ProfesorService;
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

        System.out.println("Seleccionar profesores mejores pagados CRITERIA");
        profesorService.obtenerMejoresPagadosCriteria().forEach(System.out::println);

        System.out.println("Seleccionar todos los profesores CRITERIA");
        profesorService.obtenerTodosCriteria().forEach(System.out::println);

        System.out.println("Seleccionar profesores por inicial CRITERIA");
        profesorService.obtenerPorInicialCriteria("C").forEach(System.out::println);
            
        System.out.println("Seleccionar profesores por nombre y activo CRITERIA");
        profesorService.obtenerDinamicoCriteria("Alberto", true).forEach(System.out::println);


            return 0;
        }
    }
}