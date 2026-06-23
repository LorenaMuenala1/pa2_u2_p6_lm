package ec.edu.uce.infrastucture.repository;

import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class TranferenciaRepositoryImpl implements TransferenciaRepository{

    @Inject
    private EntityManager em;

    @Override
    public void crear(Transferencia transferencia) {
        this.em.persist(transferencia);
    }

}
