package com.ejemplo.domain.factory;

import java.util.List;

import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.LineaPedido;
import com.ejemplo.domain.pedidos.Pedido;


// procesarPedido() sabe cuándo se se crea y qué se hace después, pero no sabe qué clase concreta se crea.
public abstract class CreadorPedido {
	
	public Pedido procesarPedido(Cliente cliente, List<LineaPedido> lineas) {
		Pedido pedido = crearPedido(cliente, lineas);
		pedido.confirmar();
		
		return pedido;
	}
	
	protected abstract Pedido crearPedido(Cliente cliente, List<LineaPedido> lineas);
}
