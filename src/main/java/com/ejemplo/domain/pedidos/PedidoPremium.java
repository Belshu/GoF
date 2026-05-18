package com.ejemplo.domain.pedidos;

public class PedidoPremium extends Pedido {

    @Override
    public String getTipo() {
        return "Pedido premium";
    }
}
