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
            

            System.out.println("-----------Buscando profesores mejores pagados native-----------");
            this.profesorService.obtenerMejoresPagadosNative().forEach(System.out::println);

            System.out.println("-----------Buscando todos los profesores native-----------");
            this.profesorService.obtenerTodosNative().forEach(System.out::println);
            
            System.out.println("-----------Buscando por edad y materia native-----------");
            this.profesorService.obtenerPorEdadMateriaNative(30, "Matemáticas").forEach(System.out::println);

            return 0;
        }
    }
}