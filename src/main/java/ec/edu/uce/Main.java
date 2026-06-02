package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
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

            System.out.println("-----------Buscando todos los estudiantes CRITERIA-----------");

            this.estudianteService.buscarTodosCriteria().forEach(System.out::println);

            System.out.println("-----------Buscando por nombre CRITERIA-----------");

            this.estudianteService.buscarPorNombreCriteria("Carla").forEach(System.out::println);

            System.out.println("-----------Buscando por nombre y apellido Dinamico CRITERIA-----------");
            System.out.println("-----------Caso 1-----------");
            this.estudianteService.buscarDinamico("Vale", null).forEach(System.out::println);

            System.out.println("-----------Caso 2-----------");
            this.estudianteService.buscarDinamico("Aracely", "Muenala").forEach(System.out::println);

             System.out.println("-----------Caso 3-----------");
            this.estudianteService.buscarDinamico(null, "Muenala").forEach(System.out::println);

            System.out.println("-----------Caso 4-----------");
            this.estudianteService.buscarDinamico(null, null).forEach(System.out::println);



            return 0;
        }
    }
}