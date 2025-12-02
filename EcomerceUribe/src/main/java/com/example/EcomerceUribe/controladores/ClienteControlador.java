package com.example.EcomerceUribe.controladores;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.modelos.DTOS.UsuarioGenericoDTO;
import com.example.EcomerceUribe.modelos.Usuario;
import com.example.EcomerceUribe.servicios.ServiciosCliente;
import com.example.EcomerceUribe.servicios.UsuarioServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name="Controlador para operaciones en la tabla clientes")
public class ClienteControlador {

    @Autowired
    ServiciosCliente servicio;

    @Operation(summary = "Crear un cliente en la BD")
    @PostMapping(produces = "application/json")
    public ResponseEntity<ClienteDTO> guardar(@RequestBody Cliente datos){
        ClienteDTO respuesta=this.servicio.guardarCliente(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @Operation(summary = "Listar todos los clientes guardados en la BD")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<ClienteDTO>>listar(){
        List<ClienteDTO> respuesta=this.servicio.buscarTodosLosClientes();
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    @Operation(summary = "Buscar un cliente en la BD")
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ClienteDTO>buscarPorId(@PathVariable Integer id){
        ClienteDTO respuesta=this.servicio.buscarClientePorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    @Operation(summary = "Eliminar un cliente en la BD")
    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        this.servicio.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Modifica ciudad y direccion de un cliente en la BD")
    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ClienteDTO> modificar(@PathVariable Integer id,@RequestBody Cliente datos){
        ClienteDTO respuesta=this.servicio.actualizarCliente(id,datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

}
