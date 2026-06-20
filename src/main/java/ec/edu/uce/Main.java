package ec.edu.uce;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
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
        private AlumnoService alumnoService;

        @Inject
        private MateriaService materiaService;
       

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");


            //.out.println("---------------Alumno que tomo dos materias------------------ ");
/* 
            Alumno a1 = new Alumno();
            a1.setNombre("Lorena");
            
            Materia m1 = new Materia();
            m1.setNombre("Ingles");
            m1.setNumeroCreditos(10);

            Materia m2 = new Materia();
            m2.setNombre("Frances");
            m2.setNumeroCreditos(3);

            List<Materia> materias = List.of(m1,m2);
          
            a1.setMaterias(materias);

            //Insert mediante el service de alumno 
            this.alumnoService.guardar(a1);

         */

            //System.out.println("---------------Materia que toman dos alumnos ------------------ ");


            /* 
            Materia m3 = new Materia();
            m3.setNombre("Chino");
            m3.setNumeroCreditos(7);

            Alumno a1 = new Alumno();
            a1.setNombre("Jhope");
            a1.setMaterias(List.of(m3));

            Alumno a2 = new Alumno();
            a2.setNombre("Jungkook");
            a2.setMaterias(List.of(m3));

            List<Alumno> alumnos = List.of(a1,a2);

            m3.setAlumnos(alumnos);

            this.materiaService.guardar(m3);

            */

            //Consulta por id de materia 
            System.out.println("-------------Consulta por id de materia----------------");

            //System.out.println(this.materiaService.buscarPorId(1));

            /*
            Materia materia = materiaService.buscarPorId(1);
            for (Alumno alumno : materia.getAlumnos()) {
            System.out.println(alumno);
            
            */
            System.out.println("-------------Consulta materia de alumno ----------------");

            Alumno alum1 = alumnoService.consultarPorId(5);
            for (Materia mat1 : alum1.getMaterias()){
                System.out.println(mat1);
            }

















            return 0;
        }
    }
}