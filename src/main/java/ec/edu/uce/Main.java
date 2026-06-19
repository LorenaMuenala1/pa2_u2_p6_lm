package ec.edu.uce;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ActorSevice;
import ec.edu.uce.application.service.PeliculaService;
import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.model.Pelicula;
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
        private ActorSevice actorService;

        @Inject
        private PeliculaService peliculaService;

        @Override
        public int run(String... args) throws Exception {

        
        Actor actor1 = new Actor();
        actor1.setNombre("Robert Downey Jr.");

        Actor actor2 = new Actor();
        actor2.setNombre("Chris Evans");

        actorService.guardar(actor1);
        actorService.guardar(actor2);

      
        Pelicula pelicula1 = new Pelicula();
        pelicula1.setTitulo("Avengers");

        Pelicula pelicula2 = new Pelicula();
        pelicula2.setTitulo("Iron Man");

        peliculaService.guardar(pelicula1);
        peliculaService.guardar(pelicula2);

            
        List<Actor> actoresIronMan = new ArrayList<>();
        actoresIronMan.add(actor1);
        actoresIronMan.add(actor2);

        pelicula2.setActores(actoresIronMan);


            return 0;
        }
    }
}