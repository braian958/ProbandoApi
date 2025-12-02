package com.example.EcomerceUribe.repositorios;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEmpleadoRepositorio extends JpaRepository <Empleado , Integer> {

    List<Empleado> findByCargo(String cargo);
    List<Empleado> findBySalario(Integer salario);
    List<Empleado> findBySede(String sede);

}
