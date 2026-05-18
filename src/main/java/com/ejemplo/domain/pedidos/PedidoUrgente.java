package com.ejemplo.domain.pedidos;

import java.util.List;

import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.LineaPedido;

public class PedidoUrgente extends Pedido{

	public PedidoUrgente(Cliente cliente, List<LineaPedido> lineas) {
		super(cliente, lineas);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getTipoPedido() {
		// TODO Auto-generated method stub
		return "Pedido urgente";
	}
	
	@Override
	public double calcularTotal() {
		return super.calcularTotal() + 5.99;
	}
}
