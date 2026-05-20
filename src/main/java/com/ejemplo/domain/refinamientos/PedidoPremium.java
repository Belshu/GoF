package com.ejemplo.domain.refinamientos;

import com.ejemplo.domain.Pedido;
import com.ejemplo.pagos.MetodoPago;

public class PedidoPremium extends Pedido {

    public PedidoPremium(MetodoPago metodoPago) {
        super(metodoPago);
    }

    @Override
    public void confirmarPedido(double total) {
        System.out.println("Confirmando pedido premium");
        metodoPago.procesarPago(total + 10);
    }
}