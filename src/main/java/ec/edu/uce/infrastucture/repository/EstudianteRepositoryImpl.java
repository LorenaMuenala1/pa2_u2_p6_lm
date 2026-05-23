package ec.edu.uce.infrastucture.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional //
public class EstudianteRepositoryImpl implements EstudianteRepository {

    // Permite interactuar con la base de datos, realizar consultas, insertar,
    // actualizar y eliminar registros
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
        // estudiante debe tener un id para que se actualice el registro
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionar(id));

    }

    @Override
    public List<Estudiante> seleccionarTodos() {
        // Typed Query
        String jpql = "select e from Estudiante e";
        TypedQuery<Estudiante> query = this.em.createQuery(jpql, Estudiante.class);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombre(String nombre) {

        String jpql = "select e from Estudiante e where e.nombre = :nombre";
        TypedQuery<Estudiante> miQuery = this.em.createQuery(jpql, Estudiante.class);
        miQuery.setParameter("nombre", nombre);
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
        String jpql = "select e from Estudiante e where e.cedula = :cedula";
        TypedQuery<Estudiante> miQuery = this.em.createQuery(jpql, Estudiante.class);
                miQuery.setParameter("cedula", cedula);
        return miQuery.getSingleResult();

    }

    /*
     * Query
     * 1.1 TypedQuery:Resultados tipados, conoczco el tipo de resultado que espero
     * obtener
     * 1.2 NamedQuery: consulta predefinida, lo que facilita su reutilización en
     * diferentes partes de la aplicación.
     * 
     */

}
