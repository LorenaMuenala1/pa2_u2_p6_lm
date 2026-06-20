package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.repository.ActorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorSevice {
    @Inject
    private ActorRepository actorRepository;

    public void guardar(Actor actor){
        this.actorRepository.insertar(actor);

    }

    public Actor buscarPorId(Integer id){
        return this.actorRepository.buscar(id);
    }

}
