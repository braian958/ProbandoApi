package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.modelos.DTOS.UsuarioGenericoDTO;
import com.example.EcomerceUribe.modelos.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IClienteMapa {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "referenciaPago", target = "referenciaPago")
    @Mapping(source = "departamentos", target = "departamentos")
    @Mapping(source = "ciudad", target = "ciudad")
    ClienteDTO convertir_cliente_a_clienteDTO(Cliente cliente);
    List<ClienteDTO> convertir_lista_a_listadtocliete(List<Cliente> lista);

}
