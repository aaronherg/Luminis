package com.gooservis.luminis.DAO.Administracion;

import com.gooservis.luminis.Models.Administracion.RolAdministracion;
import com.gooservis.luminis.Parameters.Administracion.RolAdministracionActualizarParameters;
import com.gooservis.luminis.Parameters.Administracion.RolAdministracionAgregarParameters;
import java.util.List;

public interface RolAdministracionDataSet {
    RolAdministracion create(RolAdministracionAgregarParameters parametro, String actor);

    RolAdministracion update(RolAdministracionActualizarParameters parametro, String actor);

    RolAdministracion findById(Long id);

    RolAdministracion findByUuid(String uuid);

    List<RolAdministracion> findAll();

    boolean existsNombre(String nombre, String excluirUuid);

    boolean enUso(Long id);


    boolean delete(Long id, String actor);

    List<java.util.Map<String, Object>> modulos();
}
