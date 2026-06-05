package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;
    public void guardar(Profesor profesor) {
        this.profesorRepository.crear(profesor);
    }
    
    public void actualizar(Profesor profesor) {
        this.profesorRepository.actualizar(profesor);
    }
    public Profesor buscar(Integer id) {
        return this.profesorRepository.seleccionar(id);
    }

    public void eliminar(Integer id) {
        this.profesorRepository.eliminar(id);
    }

    public List<Profesor> obtenerMejoresPagados() {
        return this.profesorRepository.seleccionarMejoresPagados();
    }

    public List<Profesor> obtenerTodos() {
        return this.profesorRepository.seleccionarTodos();
    }

    public List<Profesor> obtenerPorInicial(String inicial) {
        return this.profesorRepository.seleccionarPorInicial(inicial);
    }

    public Profesor obtenerMasJoven() {
        return this.profesorRepository.seleccionarMasJoven();
    }

    public List<Profesor> obtenerPorEdadMateria( Integer edad,String materia) {
        return this.profesorRepository.seleccionarPorEdadMateria(edad,  materia);
    }

    //Typed Queries

    public List<Profesor> obtenerMejoresPagadosTyped() {
        return this.profesorRepository.seleccionarMejoresPagadosTyped();
    }

    public List<Profesor> obtenerTodosTyped() {
        return this.profesorRepository.seleccionarTodosTyped();
    }

    public List<Profesor> obtenerPorInicialTyped(String inicial) {
        return this.profesorRepository.seleccionarPorInicialTyped(inicial);
    }

    //Native Queries
    public List<Profesor> obtenerMejoresPagadosNative() {
        return this.profesorRepository.seleccionarMejoresPagadosNative();
    }

    public List<Profesor> obtenerTodosNative() {
        return this.profesorRepository.seleccionarTodosNative();
    }

    public List<Profesor> obtenerPorEdadMateriaNative( Integer edad,String materia) {
        return this.profesorRepository.seleccionarPorEdadMateriaNative(edad,  materia);
    }

    //Criteria API Queries
    public List<Profesor> obtenerMejoresPagadosCriteria() {
        return this.profesorRepository.seleccionarMejoresPagadosCriteria();
    }   

    public List<Profesor> obtenerTodosCriteria() {
        return this.profesorRepository.seleccionarTodosCriteria();
    }

    public List<Profesor> obtenerPorInicialCriteria(String inicial) {
        return this.profesorRepository.seleccionarPorInicialCriteria(inicial);
    }

    public List<Profesor> obtenerDinamicoCriteria(String nombre, Boolean activo) {
        return this.profesorRepository.seleccionarDinamicoCriteria(nombre, activo);
    }
    
    

}
