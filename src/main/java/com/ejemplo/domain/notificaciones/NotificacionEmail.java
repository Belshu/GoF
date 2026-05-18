package com.ejemplo.domain.notificaciones;

public class NotificacionEmail extends Notificacion {

    @Override
    public String enviar() {
        return "Email enviado";
    }
}
