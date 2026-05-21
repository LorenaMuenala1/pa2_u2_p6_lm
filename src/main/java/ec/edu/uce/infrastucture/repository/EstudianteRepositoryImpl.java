package ec.edu.uce.infrastucture.repository;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional //
public class EstudianteRepositoryImpl implements EstudianteRepository {

    //Permite interactuar con la base de datos, realizar consultas, insertar, actualizar y eliminar registros
    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionar(Integer id) {
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.em.merge(estudiante);
        //estudiante debe tener un id para que se actualice el registro 
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionar(id));

    }


}
