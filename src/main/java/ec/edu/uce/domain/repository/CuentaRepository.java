package ec.edu.uce.domain.repository;


import ec.edu.uce.domain.model.Cuenta;

public interface CuentaRepository {
     void crear(Cuenta cuenta);

    Cuenta buscarPorId(Integer id);

    void actualizar(Cuenta cuenta);

    public Cuenta findByNumeroCuenta(String numeroCuenta);

}