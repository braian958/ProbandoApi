package com.example.EcomerceUribe.controladores;

import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
import com.example.EcomerceUribe.servicios.ServicioPedido;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/pedidos")
@Tag(name="Controlador para operaciones en la tabla clientes")
public class PedidoControlador {


    @Autowired
    ServicioPedido servicio;

    @Operation(summary = "Crear un pedido en la BD")
    @PostMapping(produces = "application/json")
    public ResponseEntity<PedidoDTO> guardar(@RequestBody Pedido datos){
        PedidoDTO respuesta=this.servicio.guardarPedidoGenerico(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    //listarTodos
    @Operation(summary = "Listar todos los pedidos guardados en la BD")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<PedidoDTO>>listar(){
        List<PedidoDTO> respuesta=this.servicio.buscarTodosLosPedidos();
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //buscarPorId
    @Operation(summary = "Buscar un pedido en la BD")
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<PedidoDTO>buscarPorId(@PathVariable Integer id){
        PedidoDTO respuesta=this.servicio.buscarPedidoPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //eliminar
    @Operation(summary = "Eliminar un pedido en la BD")
    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        this.servicio.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }

    //modificar
    @Operation(summary = "Modifica fecha de entrega y costo de envio de un pedido en la BD")
    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<PedidoDTO> modificar(@PathVariable Integer id, @RequestBody Pedido datos){
        PedidoDTO respuesta=this.servicio.actualizarPedido(id,datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

}
