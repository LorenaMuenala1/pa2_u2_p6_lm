package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Matricula;
import ec.edu.uce.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MatriculaService {

    @Inject
    private MatriculaRepository matriculaRepository;

    @Transactional
    public void registrarMatricula(Matricula matricula) {
        this.matriculaRepository.insertar(matricula);
    }

}
