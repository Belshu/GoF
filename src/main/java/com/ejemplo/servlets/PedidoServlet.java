package com.ejemplo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ejemplo.domain.facturas.Factura;
import com.ejemplo.domain.notificaciones.Notificacion;
import com.ejemplo.domain.pedidos.Pedido;
import com.ejemplo.factory.IFactoria;
import com.ejemplo.factory.FactoriaNormal;
import com.ejemplo.factory.FactoriaPremium;

/**
 * Servlet implementation class PedidoServlet
 */
@WebServlet("/pedido")
public class PedidoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PedidoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String tipo = request.getParameter("TIPO_PEDIDO");
		
		IFactoria fabrica;
		
		if("premium".equals(tipo)) {
			fabrica = new FactoriaPremium();
		} else {
			fabrica = new FactoriaNormal();
		}
		
		Pedido pedido = fabrica.crearPedido();
        Factura factura = fabrica.crearFactura();
        Notificacion notificacion = fabrica.crearNotificacion();
        
        request.setAttribute("PEDIDO", pedido);
        request.setAttribute("FACTURA", factura);
        request.setAttribute("NOTIFICACION", notificacion);

        request.getRequestDispatcher("resultado.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
