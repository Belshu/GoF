package com.ejemplo.domain.factory;

import java.util.List;

import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.LineaPedido;
import com.ejemplo.domain.pedidos.Pedido;
import com.ejemplo.domain.pedidos.PedidoUrgente;

public class CreadorPedidoUrgente extends CreadorPedido{

	@Override
	protected Pedido crearPedido(Cliente cliente, List<LineaPedido> lineas) {
		// TODO Auto-generated method stub
		return new PedidoUrgente(cliente, lineas);
	}

}
