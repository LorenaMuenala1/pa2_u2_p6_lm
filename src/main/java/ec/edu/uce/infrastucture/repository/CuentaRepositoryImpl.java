package ec.edu.uce.infrastucture.repository;

import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CuentaRepositoryImpl implements CuentaRepository{

    @Inject
    private EntityManager em;

    @Override
    public void crear(Cuenta cuenta) {
        this.em.persist(cuenta);
    }

    @Override
    public Cuenta buscarPorId(Integer id) {
        return this.em.find(Cuenta.class, id);
    }

    @Override
    public void actualizar(Cuenta cuenta) {
        this.em.merge(cuenta);
    }

    @Override
    public Cuenta findByNumeroCuenta(String numeroCuenta) {

        return em.createQuery(
                    "SELECT c FROM Cuenta c WHERE c.numeroCuenta = :num",
                    Cuenta.class)
                .setParameter("num", numeroCuenta)
                .getSingleResult();
    }

   

  
}
