package com.gooservis.luminis.Services.Administracion;

import com.gooservis.luminis.Models.Administracion.ConfiguracionNotificacion;
import com.gooservis.luminis.Parameters.Administracion.ServicioSmtpParameters;
import com.gooservis.luminis.Parameters.Administracion.ServicioWhatsappParameters;

public interface ServicioNotificacionService {
    ConfiguracionNotificacion obtener();

    ConfiguracionNotificacion guardarSmtp(ServicioSmtpParameters parametro, String actor);

    void probarSmtp(String destino);

    ConfiguracionNotificacion guardarWhatsapp(ServicioWhatsappParameters parametro, String actor);

    void probarWhatsapp(String destino);
}
