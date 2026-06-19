package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.MedicoService;
import ec.edu.uce.domain.model.Cita;
import ec.edu.uce.domain.model.Medico;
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
        private MedicoService medicoService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");

            Medico m1 = new Medico();
            m1.setNombre("Lorena");
            m1.setEspecialidad("Medicina General");

            Medico m2 = new Medico();
            m2.setNombre("Andrea");
            m2.setEspecialidad("Odontologia");

            List<Cita> citas = new ArrayList<>();
            List<Cita> citasExtras = new ArrayList<>();


            Cita c1 = new Cita();
            c1.setFecha(LocalDate.of(2026, 6, 13));
            c1.setMotivo("Consulta General");
            c1.setPaciente("Alejandra Espinoza");
            c1.setMedico(m1);

            Cita c2 = new Cita();
            c2.setFecha(LocalDate.of(2016,6,14));
            c2.setMotivo("Emergencia");
            c2.setPaciente("Oscar Perez");
            c2.setMedico(m1);

            Cita c3 = new Cita();
            c3.setFecha(LocalDate.of(2016,4,14));
            c3.setMotivo("Consulta General");
            c3.setPaciente("Amira Fernandez");
            c3.setMedico(m2);

            citas.add(c1);
            citas.add(c2);
            citasExtras.add(c3);

            m1.setCitas(citas);
            m2.setCitas(citasExtras);
            this.medicoService.guardar(m1);
            this.medicoService.guardar(m2);
            

            return 0;
        }
    }
}