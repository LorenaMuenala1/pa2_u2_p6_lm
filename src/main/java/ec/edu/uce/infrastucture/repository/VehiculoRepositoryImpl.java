package ec.edu.uce.infrastucture.repository;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Vehiculo vehiculo) {
        this.em.persist(vehiculo);
    }

    @Override
    public Vehiculo buscar(Integer id) {
        return this.em.find(Vehiculo.class, id);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.em.merge(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.buscar(id));
    }

}
