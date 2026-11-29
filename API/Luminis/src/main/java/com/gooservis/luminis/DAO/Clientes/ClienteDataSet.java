package com.gooservis.luminis.DAO.Clientes;

import com.gooservis.luminis.Models.Clientes.Cliente;
import com.gooservis.luminis.Parameters.Clientes.ClienteActualizarParameters;
import com.gooservis.luminis.Parameters.Clientes.ClienteDatosParameters;
import com.gooservis.luminis.Parameters.Response.PaginationResponse;
import java.util.List;

public interface ClienteDataSet {
    Cliente create(ClienteDatosParameters parametro, String actor);

    Cliente update(ClienteActualizarParameters parametro, String actor);

    Cliente findById(Long id);

    Cliente findByUuid(String uuid);

    List<Cliente> findAll();

    PaginationResponse<Cliente> findAllPages(Integer page, Integer size, String buscar, String estado);

    boolean existsDocumento(String documento, String excluirUuid);

    Long crearSuscripcion(Long clienteId, String actor);

    Long crearRolPropietario(Long clienteId, String nombre, String actor);

    boolean delete(Long id, String actor);
}
