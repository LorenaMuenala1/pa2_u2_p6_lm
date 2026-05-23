package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepository {
    void crear(Estudiante estudiante);
    Estudiante seleccionar(Integer id);
    void actualizar(Estudiante estudiante);
    void eliminar(Integer id);

    public List<Estudiante> seleccionarTodos();
    public List<Estudiante> seleccionarPorNombre(String nombre);

    public Estudiante seleccionarPorCedula(String cedula);


}
