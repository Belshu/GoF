package com.ejemplo.domain;

import com.ejemplo.pagos.MetodoPago;

public abstract class Pedido {
	protected MetodoPago metodoPago;

    public Pedido(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public abstract void confirmarPedido(double total);
}
