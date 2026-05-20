package com.ejemplo.notificaciones;

public class AdaptadorEmail implements Notificador{
	private SistemaEmailAntiguo sistemaAntiguo;
	
	public AdaptadorEmail() {
		sistemaAntiguo = new SistemaEmailAntiguo();
	}
	
	@Override
	public void enviarMensaje(String mensaje) {
		sistemaAntiguo.send(mensaje);
	}
}
