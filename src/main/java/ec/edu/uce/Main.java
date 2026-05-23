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


            System.out.println("-----------Buscando todos los estudiantes-----------");
            estudianteService.buscarTodos().forEach(System.out::println);

            System.out.println("-----------Buscando por nombre-----------");
            estudianteService.buscarPorNombre("Aracely").forEach(System.out::println);

            System.out.println("-----------Buscando por cedula-----------");
            System.out.println(estudianteService.buscarPorCedula("1543234567"));

    
            return 0;
        }
    }
}