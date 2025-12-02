package com.example.EcomerceUribe.repositorios;
import com.example.EcomerceUribe.modelos.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductoRepositorio extends JpaRepository <Producto, Integer> {

    Optional<Producto> findByNombre(String nombre);
    List<Producto> findByDescripcion(String descripcion);
    List<Producto> findByPrecioUnitario(Integer precioUnitario);
    List<Producto> findByMarca(String marca);
    List<Producto> findByaplicaDescuento(boolean aplicaDescuento);

}


