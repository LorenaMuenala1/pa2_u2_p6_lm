package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Medico;
import ec.edu.uce.domain.repository.MedicoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class MedicoService {

    @Inject
    private MedicoRepository medicoRepository;

    public void guardar(Medico medico){
        this.medicoRepository.insertar(medico);
    }
}
