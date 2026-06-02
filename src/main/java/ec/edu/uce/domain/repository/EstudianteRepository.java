package ec.edu.uce.domain.repository;

import java.time.LocalDate;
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

    //NAMED QUERY
    public List<Estudiante> seleccionarPorgenero ( String genero);
    public List<Estudiante> seleccionarPorgeneroTyped ( String genero);
    public List<Estudiante> seleccionarPorRangoFecha (LocalDate fechaInicio, LocalDate fechaFin);
    public Long seleccionarContar ();

    //Criteri API 
    public List<Estudiante> seleccionarTodosCriteria();
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre);
    public List<Estudiante> seleccionarDinamicoCriteria (String nombre, String pellido);






}
