package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Alumno;

public interface AlumnoRepository {

    void insertar (Alumno alumno);

    Alumno consultar (Integer id);

}
