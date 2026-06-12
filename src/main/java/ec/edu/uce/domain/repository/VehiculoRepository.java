package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Vehiculo;

public interface VehiculoRepository {
    void insertar(Vehiculo vehiculo);
    Vehiculo buscar(Integer id);
    void actualizar(Vehiculo vehiculo);
    void eliminar(Integer id);

}
