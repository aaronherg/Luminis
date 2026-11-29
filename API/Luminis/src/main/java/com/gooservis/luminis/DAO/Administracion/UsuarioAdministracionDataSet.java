package com.gooservis.luminis.DAO.Administracion;

import com.gooservis.luminis.Models.Administracion.UsuarioAdministracion;
import com.gooservis.luminis.Parameters.Administracion.UsuarioAdministracionActualizarParameters;
import com.gooservis.luminis.Parameters.Administracion.UsuarioAdministracionAgregarParameters;
import com.gooservis.luminis.Parameters.Administracion.UsuarioAdministracionPerfilParameters;
import java.util.List;

public interface UsuarioAdministracionDataSet {
    UsuarioAdministracion create(UsuarioAdministracionAgregarParameters parametro, String contrasenaHash, String actor);

    UsuarioAdministracion update(UsuarioAdministracionActualizarParameters parametro, String actor);

    UsuarioAdministracion actualizarPerfil(Long usuarioAdministracionId, UsuarioAdministracionPerfilParameters parametro, String actor);

    UsuarioAdministracion findById(Long id);

    UsuarioAdministracion findByUuid(String uuid);

    List<UsuarioAdministracion> findAll();

    boolean existsUsuario(String usuario);

    boolean rolesValidos(List<Long> rolesIds);

    void reemplazarRoles(Long usuarioAdministracionId, List<Long> rolesIds, String actor);

    void actualizarContrasena(Long usuarioAdministracionId, String contrasenaHash, String actor);

    boolean delete(Long id, String actor);
}
