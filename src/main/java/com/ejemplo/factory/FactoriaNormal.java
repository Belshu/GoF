package com.ejemplo.factory;

import com.ejemplo.domain.facturas.Factura;
import com.ejemplo.domain.facturas.FacturaNormal;
import com.ejemplo.domain.notificaciones.Notificacion;
import com.ejemplo.domain.notificaciones.NotificacionEmail;
import com.ejemplo.domain.pedidos.Pedido;
import com.ejemplo.domain.pedidos.PedidoNormal;

public class FactoriaNormal implements IFactoria{

	@Override
	public Pedido crearPedido() {
		return new PedidoNormal();
	}

	@Override
	public Factura crearFactura() {
		return new FacturaNormal();
	}

	@Override
	public Notificacion crearNotificacion() {
		return new NotificacionEmail();
	}

}
