package com.gooservis.luminis.Services.Administracion;

import com.gooservis.luminis.Models.Administracion.RolAdministracion;
import com.gooservis.luminis.Parameters.Administracion.RolAdministracionActualizarParameters;
import com.gooservis.luminis.Parameters.Administracion.RolAdministracionAgregarParameters;

public interface RolAdministracionService {
    Object crear(RolAdministracionAgregarParameters parametro, String actor);

    Object actualizar(RolAdministracionActualizarParameters parametro, String actor);

    RolAdministracion id(Long id);

    RolAdministracion uuid(String uuid);

    Object all();

    Object modulos();

    boolean eliminar(Long id, String actor);
}
