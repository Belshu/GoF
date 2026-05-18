package com.ejemplo.domain.notificaciones;

public class NotificacionSMS extends Notificacion {
    @Override
    public String enviar() {
        return "SMS enviado";
    }
}