package ec.edu.uce;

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


            /* 
        Pelicula p1 = new Pelicula();
        p1.setTitulo("BlancaNieves");

        Actor a1 = new Actor();
        a1.setNombre("James Brooklyn");
        a1.setPeliculas(List.of(p1));

        Actor a2 = new Actor();
        a2.setNombre("Juls Jeon");
        a2.setPeliculas(List.of(p1));


        List<Actor> actores = List.of(a1,a2);

        p1.setActores(actores);

        this.peliculaService.guardar(p1);

      
        Actor a3 = new Actor();
        a3.setNombre("Noah Sandler");

        Pelicula p3 = new Pelicula();
        p3.setTitulo("Rapunzel");

        Pelicula p4 = new Pelicula();
        p4.setTitulo("Trnasformers");

        List<Pelicula> peliculas = List.of(p3,p4);
        a3.setPeliculas(peliculas);

        this.actorService.guardar(a3);


        */

        System.out.println("---------Actor por Id y lista de peliculas ---------------------------");
        Actor a1 = this.actorService.buscarPorId(6);
        System.out.println(a1);

        for(Pelicula pelicula : a1.getPeliculas()){
            System.out.println(pelicula);
        }

        System.out.println("---------Pelicula por id y Lista de Actores---------------------------");

        Pelicula p1 = this.peliculaService.buscarPorId(5);
        System.out.println(p1);

        for (Actor actor : p1.getActores()){
            System.out.println(actor);
        }



       

        
        



        


            return 0;
        }
    }
}