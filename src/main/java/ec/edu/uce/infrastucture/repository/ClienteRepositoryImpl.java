package ec.edu.uce.infrastucture.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Cliente cliente) {
        this.em.persist(cliente);
    }

}
