package com.ejemplo.pagos;

public class PagoTransferencia implements MetodoPago {
	@Override
	public void procesarPago(double cantidad) {
		System.out.println("Pago por transferencia bancaria: " + cantidad + "€");
	}
}
