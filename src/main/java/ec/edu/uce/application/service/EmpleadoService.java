package ec.edu.uce.application.service;


import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmpleadoService {

    @Inject
    private EmpleadoRepository empleadoRepository;
   
    


    @Transactional
    public void guardar(Empleado empleado){
        /*Ciudadano c3 = new Ciudadano();
            c3.setNombre("Lucia");
            c3.setFechaNacimiento(
            LocalDateTime.of(2001, 6, 3, 3, 02));
            this.ciudadanoService.guardar(c3);
            c3.setNombre("Estrella");
            empleado.setCiudadano(c3);*/
        this.empleadoRepository.insertar(empleado);

    }

}


//conjunto de instrucciones que se ejecutan de manera completa o no se ejecuta ninguna de las instrucciones