package ec.edu.uce.infrastucture.repository;

import java.time.LocalDate;
import java.util.List;

import org.postgresql.core.NativeQuery;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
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

    // Typed Query
    @Override
    public List<Estudiante> seleccionarTodos() {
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

    // NAMED QUERY
    @Override
    public List<Estudiante> seleccionarPorgenero(String genero) {
        Query myQuery= this.em.createNamedQuery("Estudiante.buscarPorGenero");
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarPorgeneroTyped(String genero) {
        TypedQuery<Estudiante> myQuery= this.em.createNamedQuery("Estudiante.buscarPorGenero",Estudiante.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        myQuery.setParameter("inicio", fechaInicio);
        myQuery.setParameter("fin", fechaFin);
        return myQuery.getResultList();
    }

    @Override
    public Long seleccionarContar() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return myQuery.getSingleResult();
        
    }
    //NATIVE QUERY -NO HAY ABSTRACCION 
    //LENGUAJE ORIGINAL DE LA BASE DE DATOS
    //SE USA SQL PURO NO JQPL
    //MAS EFICIENTE EN CONSULTAS COMPLEJAS

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccioanrTodosNative() {
        Query myQuery = this.em.createNativeQuery("select * from estudiante",Estudiante.class);
        return myQuery.getResultList();
    }
    
    
    



















    //Named Query
    //consultas reutilizables, debe estar a nivel de entidad
    //Query a la base de datos que le damos un nombre para poder reutilizar
    //una sola declaracion a nivel de entidad
    
    /*
     * Query JPQL Query
     * 1.1 TypedQuery:Resultados tipados, conoczco el tipo de resultado que espero
     * obtener
     * 1.2 NamedQuery: consulta predefinida, lo que facilita su reutilización en
     * diferentes partes de la aplicación.
     * 
     */

}
