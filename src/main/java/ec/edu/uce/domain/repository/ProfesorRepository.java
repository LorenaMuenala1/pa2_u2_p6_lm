package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {
    void crear(Profesor profesor);
    Profesor seleccionar(Integer id);
    void actualizar(Profesor profesor);
    void eliminar(Integer id);

    //Buscar profesores activos y con sueldo mayor a 1000
    List<Profesor> seleccionarMejoresPagados();
    //Listar todos los profesores
    List<Profesor> seleccionarTodos();
    //Buscar profesores por la inicial de su nombre
    List<Profesor> seleccionarPorInicial(String inicial);
    //Buscar el profesor más joven
    Profesor seleccionarMasJoven();
    //Buscar profesores mayores de 30 años y que enseñen la materia Matemáticas
    List<Profesor> seleccionarPorEdadMateria( Integer edad, String materia);

    //Typed Queries
    List<Profesor> seleccionarMejoresPagadosTyped();
    List<Profesor> seleccionarTodosTyped();
    List<Profesor> seleccionarPorInicialTyped(String inicial);

    //Native Queries
    List<Profesor> seleccionarMejoresPagadosNative();
    List<Profesor> seleccionarTodosNative();
    List<Profesor> seleccionarPorEdadMateriaNative( Integer edad, String materia);
    

    //Criteria API Query
    List<Profesor> seleccionarMejoresPagadosCriteria();
    List<Profesor> seleccionarTodosCriteria();
    List<Profesor> seleccionarPorInicialCriteria(String inicial);
    List<Profesor> seleccionarDinamicoCriteria(String nombre, Boolean activo);



}
