package com.ejemplo.pagos;

public class PagoTarjeta implements MetodoPago {

	@Override
	public void procesarPago(double cantidad) {
		System.out.println("Pago con tarjeta: " + cantidad + "€");
	}

}
