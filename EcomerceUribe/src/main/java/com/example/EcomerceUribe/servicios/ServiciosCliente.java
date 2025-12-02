package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.modelos.DTOS.UsuarioGenericoDTO;
import com.example.EcomerceUribe.modelos.Usuario;
import com.example.EcomerceUribe.modelos.mapas.IClienteMapa;
import com.example.EcomerceUribe.repositorios.IClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ServiciosCliente {

    @Autowired
    private IClienteRepositorio repositorio;

    @Autowired
    private IClienteMapa mapa;

    public ClienteDTO guardarCliente(Cliente datosCliente){

        if(this.repositorio.findByReferenciaPago(datosCliente.getReferenciaPago()).isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe una referencia de pago, hazlo de nuevo"
            );
        }

        if(datosCliente.getDireccion()==null || datosCliente.getDireccion().isBlank() ){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre del usuario es obligatorio"
            );
        }

        Cliente clienteQueGuardoElRepo=this.repositorio.save(datosCliente);
        if(clienteQueGuardoElRepo==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el usuario en la base de datos"
            );
        }
        return this.mapa.convertir_cliente_a_clienteDTO(clienteQueGuardoElRepo);
    }

    //Buscar todos usuarios (Lista)
    public List<ClienteDTO> buscarTodosLosClientes(){
        List<Cliente> listaDeclientesConsultados=this.repositorio.findAll();
        return this.mapa.convertir_lista_a_listadtocliete(listaDeclientesConsultados);
    }

    //Buscar Un usuario por ID
    public ClienteDTO buscarClientePorId(Integer id){
        Optional<Cliente> clienteQueEstoyBuscando=this.repositorio.findById(id);
        if(!clienteQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun cliemnte con el id "+id+" suministrado"
            );
        }
        Cliente clienteEncontrado = clienteQueEstoyBuscando.get();
        return this.mapa.convertir_cliente_a_clienteDTO(clienteEncontrado);
    }

    //eliminar usuario
    public void eliminarCliente(Integer id){
        Optional<Cliente> clienteQueEstoyBuscando=this.repositorio.findById(id);
        if(!clienteQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun cliente con el id "+id+" suministrado"
            );
        }
        Cliente clienteEncontrado = clienteQueEstoyBuscando.get();
        try{
            this.repositorio.delete(clienteEncontrado);
        }catch(Exception error){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el cliente, "+error.getMessage()
            );
        }
    }

    //modificar algunos datos de un usuario
    public ClienteDTO actualizarCliente(Integer id, Cliente datosActualizados){
        Optional<Cliente> clienteQueEstoyBuscando=this.repositorio.findById(id);
        if(!clienteQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun cliente con el id "+id+" suministrado"
            );
        }
        Cliente clienteEncontrado = clienteQueEstoyBuscando.get();
        //APLIQUE VALIDACIONES SOBRE LOS DATOS QUE MANDARON DESDE EL FRONT
        //ACTUALIZO LOS CAMPOS QUE SE PERMITIERON MODIFCAR
        //NOMBRE //CORREO

        clienteEncontrado.setCiudad(datosActualizados.getCiudad());
        clienteEncontrado.setDireccion(datosActualizados.getDireccion());

        //CONCLUYO LA OPERACION EN LA BASE DE DATOS
        Cliente clienteActualizado=this.repositorio.save(clienteEncontrado);

        if(clienteActualizado==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el cliente en la base de datos, intenta nuevamente"
            );
        }

        return this.mapa.convertir_cliente_a_clienteDTO(clienteActualizado);

    }

}
