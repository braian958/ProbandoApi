package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
import com.example.EcomerceUribe.modelos.mapas.IPedidoMapa;
import com.example.EcomerceUribe.repositorios.IPedidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioPedido {

    @Autowired
    private IPedidoRepositorio repositorio;

    @Autowired
    private IPedidoMapa mapa;

    //1. ACTIVADO EL SERVICIO DE GUARDADO DE DATOS
    public PedidoDTO guardarPedidoGenerico(Pedido datosPedido) {
        //LOGICA DE NEGOCIO

        //Validación de que el costo de envío no sea negativo
        if (datosPedido.getCostoEnvio() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El costo de envío no puede ser negativo"
            );
        }

        //Validación de que el monto total no sea menor o igual a cero
        if (datosPedido.getMontoTotal() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El monto total debe ser mayor que cero"
            );
        }

        //Intentar guardar el pedido
        Pedido pedidoGuardado = this.repositorio.save(datosPedido);
        if (pedidoGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el pedido en la base de datos"
            );
        }
        return this.mapa.convertir_pedido_a_pedidoDTO(pedidoGuardado);
    }

    //Buscar todos usuarios (Lista)
    public List<PedidoDTO> buscarTodosLosPedidos(){
        List<Pedido> listaDepedidoConsultados=this.repositorio.findAll();
        return this.mapa.convertir_lista_a_listadtopedido(listaDepedidoConsultados);
    }

    //Buscar Un usuario por ID
    public PedidoDTO buscarPedidoPorId(Integer id){
        Optional<Pedido> pedidoQueEstoyBuscando=this.repositorio.findById(id);
        if(!pedidoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun pedido con el id "+id+" suministrado"
            );
        }
        Pedido pedidoEncontrado = pedidoQueEstoyBuscando.get();
        return this.mapa.convertir_pedido_a_pedidoDTO(pedidoEncontrado);
    }

    //eliminar usuario
    public void eliminarPedido(Integer id){
        Optional<Pedido> pedidoQueEstoyBuscando=this.repositorio.findById(id);
        if(!pedidoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun pedido con el id "+id+" suministrado"
            );
        }
        Pedido pedidoEncontrado = pedidoQueEstoyBuscando.get();
        try{
            this.repositorio.delete(pedidoEncontrado);
        }catch(Exception error){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el pedido, "+error.getMessage()
            );
        }
    }

    //modificar algunos datos de un usuario
    public PedidoDTO actualizarPedido(Integer id, Pedido datosActualizados){
        Optional<Pedido> pedidoQueEstoyBuscando=this.repositorio.findById(id);
        if(!pedidoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun pedido con el id "+id+" suministrado"
            );
        }
        Pedido pedidoEncontrado = pedidoQueEstoyBuscando.get();
        //APLIQUE VALIDACIONES SOBRE LOS DATOS QUE MANDARON DESDE EL FRONT
        //ACTUALIZO LOS CAMPOS QUE SE PERMITIERON MODIFCAR
        //NOMBRE //CORREO

        pedidoEncontrado.setFechaEntrega(datosActualizados.getFechaEntrega());
        pedidoEncontrado.setCostoEnvio(datosActualizados.getCostoEnvio());

        //CONCLUYO LA OPERACION EN LA BASE DE DATOS
        Pedido pedidoActualizado=this.repositorio.save(pedidoEncontrado);

        if(pedidoActualizado==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el pedido en la base de datos, intenta nuevamente"
            );
        }

        return this.mapa.convertir_pedido_a_pedidoDTO(pedidoActualizado);

    }

}
