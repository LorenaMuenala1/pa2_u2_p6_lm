package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;

    public void crear(Transferencia transferencia){
        this.transferenciaRepository.crear(transferencia);
    }

    

}
