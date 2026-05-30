package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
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
        EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");

            System.out.println("-----------Buscando por genero-----------");
            estudianteService.buscarPorGenero("Femenino").forEach(System.out::println);

            System.out.println("-----------Buscando por genero typed-----------");
            estudianteService.buscarPorGenero("Masculino").forEach(System.out::println);

            System.out.println("-----------Buscando por rango fecha-----------");
            estudianteService.buscarPorRangoFecha(LocalDate.of(2003, 6, 1), LocalDate.of(2010, 4, 4))
                    .forEach(System.out::println);
            System.out.println("Total estudiantes: " + estudianteService.buscarContar());

            System.out.println("-----------Buscando todos Native-----------");
            estudianteService.buscarTodosNative().forEach(System.out::println);
            return 0;
        }
    }
}