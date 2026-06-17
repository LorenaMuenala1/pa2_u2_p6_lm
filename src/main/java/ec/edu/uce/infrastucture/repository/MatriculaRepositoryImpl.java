package ec.edu.uce.infrastucture.repository;

import ec.edu.uce.domain.model.Matricula;
import ec.edu.uce.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaRepositoryImpl implements MatriculaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Matricula matricula) {
    this.em.persist(matricula);
    }
   

}
