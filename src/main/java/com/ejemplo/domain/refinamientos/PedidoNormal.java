package com.ejemplo.domain.refinamientos;

import com.ejemplo.domain.Pedido;
import com.ejemplo.pagos.MetodoPago;

public class PedidoNormal extends Pedido{

	public PedidoNormal(MetodoPago metodoPago) {
        super(metodoPago);
    }

    @Override
    public void confirmarPedido(double total) {
        System.out.println("Confirmando pedido normal");
        metodoPago.procesarPago(total);
    }
}
