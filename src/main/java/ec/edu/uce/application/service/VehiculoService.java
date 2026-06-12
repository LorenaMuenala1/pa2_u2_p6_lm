package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    public void insertarVehiculo(Vehiculo vehiculo) {
        this.vehiculoRepository.insertar(vehiculo);
    }

    public Vehiculo buscarVehiculo(Integer id) {
        return this.vehiculoRepository.buscar(id);
    }

    public void actualizarVehiculo(Vehiculo vehiculo) {
        this.vehiculoRepository.actualizar(vehiculo);
    }

    public void eliminarVehiculo(Integer id) {
        this.vehiculoRepository.eliminar(id);
    }


}
