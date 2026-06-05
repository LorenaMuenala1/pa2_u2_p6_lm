package ec.edu.uce.infrastucture.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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

    @Override
    public List<Estudiante> seleccionarTodosCriteria() {

        //Crear una instacnia d ela clase que va a ser la encargada dd esta construccion
        CriteriaBuilder cb = this.em.getCriteriaBuilder();

        //definir el tipo de objeto que vaa retornar mi consulta
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);

        //se dfine la entidades del from 
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        //defino con que tipo de sql voy a trabajar : SELECT
        myQuery.select(root);
        //hasta aqui terminamos de construir myQuery---------------------------------------------

        //tranformar a un query ejecutable
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();
        
    }

    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        //equal 1= Que voy a comparar
        //equal 2 = contra que voy a comparar
        Predicate p1 = cb.equal(root.get("nombre"), nombre);
        myQuery.select(root).where(p1);

        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        List<Predicate> condiciones = new ArrayList<>();
        if(nombre!=null){
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(p1);
            Predicate p2 = cb.equal(root.get("apellido"), apellido);
            condiciones.add(p2);
        }

        myQuery.select(root).where(condiciones);

        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();

    }

    //3. Criteria API Query
    //Permite construir queries dinamicos al partir del uso de metodos
    //yo construyo mi consulta a traves de clases y metodos privstos por criteria api query
    
    
    



    /*
     * Query JPQL Query
     * 1.1 TypedQuery:Resultados tipados, conoczco el tipo de resultado que espero
     * obtener
     * 1.2 NamedQuery: consulta predefinida, lo que facilita su reutilización en
     * diferentes partes de la aplicación.
     * Native Query
     * Criteria API Query
     */

}
