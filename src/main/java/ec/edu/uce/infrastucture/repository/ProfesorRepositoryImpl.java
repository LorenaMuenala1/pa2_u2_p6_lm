
package ec.edu.uce.infrastucture.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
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
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {
    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionar(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionar(id));        
    }

    @Override
    public List<Profesor> seleccionarMejoresPagados() {
        String jpql = "select p from Profesor p where p.activo = true and p.sueldo > 1000";
        return this.em.createQuery(jpql, Profesor.class)
                .getResultList();
    }

    @Override
    public List<Profesor> seleccionarTodos() {
        String jpql = "select p from Profesor p";
        TypedQuery<Profesor> query = this.em.createQuery(jpql, Profesor.class);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorInicial(String inicial) {
        String jpql = "select p from Profesor p where p.nombre like :inicial";
        TypedQuery<Profesor > query = this.em.createQuery(jpql, Profesor.class)
        .setParameter("inicial", inicial + "%");

        return query.getResultList();

    }

    @Override
    public Profesor seleccionarMasJoven() {
        String jpql = "select p from Profesor p order by p.edad asc";

        TypedQuery<Profesor> query = this.em.createQuery(jpql, Profesor.class);
        query.setMaxResults(1);
        return query.getSingleResult();
    }

    @Override
    public List<Profesor> seleccionarPorEdadMateria(Integer edad, String materia) {

        String jpql = "select p from Profesor p where p.edad >:edad and p.materia=:materia";

        TypedQuery<Profesor> query = this.em.createQuery(jpql, Profesor.class)
        .setParameter("edad", edad)
        .setParameter("materia", materia);

        return query.getResultList();
    }

    //Implementación de los métodos para Named Queries
    @Override
    public List<Profesor> seleccionarMejoresPagadosTyped() {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.seleccionarMejoresPagados", Profesor.class);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarTodosTyped() {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.seleccionarTodos", Profesor.class);
        return query.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorInicialTyped(String inicial) {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.seleccionarPorInicial", Profesor.class)
                .setParameter("inicial", inicial + "%");
        return query.getResultList();
    }

    //Implementación de los métodos para Native Queries
    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarMejoresPagadosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE activo = true AND sueldo > 1000", Profesor.class);
        return myQuery.getResultList();

    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarTodosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor", Profesor.class);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorEdadMateriaNative(Integer edad, String materia) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE edad > :edad AND materia = :materia", Profesor.class)
                .setParameter("edad", edad)
                .setParameter("materia", materia);
        return myQuery.getResultList();
    }

    //Queries con Criteria API
    @Override
    public List<Profesor> seleccionarMejoresPagadosCriteria() {
            // Implementación de Criteria API para seleccionar profesores mejores pagados
            CriteriaBuilder cb = this.em.getCriteriaBuilder();
            CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
            Root<Profesor> profesor = cq.from(Profesor.class);
            Predicate activoPredicate = cb.isTrue(profesor.get("activo"));
            Predicate sueldoPredicate = cb.gt(profesor.get("sueldo"), 1000);
            cq.select(profesor).where(cb.and(activoPredicate, sueldoPredicate));
            return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarTodosCriteria() {
            // Implementación de Criteria API para seleccionar todos los profesores
            CriteriaBuilder cb = this.em.getCriteriaBuilder();
            CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
            Root<Profesor> profesor = cq.from(Profesor.class);
            cq.select(profesor);
            return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorInicialCriteria(String inicial) {
            // Implementación de Criteria API para seleccionar profesores por inicial
            CriteriaBuilder cb = this.em.getCriteriaBuilder();
            CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
            Root<Profesor> profesor = cq.from(Profesor.class);
            Predicate inicialPredicate = cb.like(profesor.get("nombre"), inicial + "%");
            cq.select(profesor).where(inicialPredicate);
            return this.em.createQuery(cq).getResultList();
    }


    @Override
    public List<Profesor> seleccionarDinamicoCriteria(String nombre, Boolean activo) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> profesor = cq.from(Profesor.class);

        Predicate predicate = cb.conjunction(); // Predicado inicial que siempre es verdadero

        if (nombre != null && !nombre.isEmpty()) {
            predicate = cb.and(predicate, cb.like(profesor.get("nombre"), nombre + "%"));
        }

        if (activo != null) {
            predicate = cb.and(predicate, cb.equal(profesor.get("activo"), activo));
        }

        cq.select(profesor).where(predicate);
        return this.em.createQuery(cq).getResultList();
    }
    



}
