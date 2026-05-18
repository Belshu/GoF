package com.ejemplo.factory;

import com.ejemplo.domain.facturas.Factura;
import com.ejemplo.domain.notificaciones.Notificacion;
import com.ejemplo.domain.pedidos.Pedido;

public interface IFactoria {
	Pedido crearPedido();
	Factura crearFactura();
	Notificacion crearNotificacion();
}
