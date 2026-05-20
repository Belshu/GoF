package com.ejemplo.pagos;

public class PagoPaypal implements MetodoPago{
	@Override
	public void procesarPago(double cantidad) {
		System.out.println("Pago con paypal: " + cantidad + "€");
	}
}
