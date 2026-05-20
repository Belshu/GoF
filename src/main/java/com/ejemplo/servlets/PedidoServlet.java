package com.ejemplo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ejemplo.domain.Pedido;
import com.ejemplo.domain.refinamientos.PedidoNormal;
import com.ejemplo.domain.refinamientos.PedidoPremium;
import com.ejemplo.pagos.MetodoPago;
import com.ejemplo.pagos.PagoPaypal;
import com.ejemplo.pagos.PagoTarjeta;
import com.ejemplo.pagos.PagoTransferencia;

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
		String tipoPedido = request.getParameter("TIPO_PEDIDO");
		String metodo = request.getParameter("METODO_PAGO");

		MetodoPago metodoPago;

		if ("paypal".equals(metodo)) {
		    metodoPago = new PagoPaypal();
		}
		else if ("transferencia".equals(metodo)) {
		    metodoPago = new PagoTransferencia();
		}
		else {
		    metodoPago = new PagoTarjeta();
		}

		Pedido pedido;

		if ("premium".equals(tipoPedido)) {
		    pedido = new PedidoPremium(metodoPago);
		}
		else {
		    pedido = new PedidoNormal(metodoPago);
		}

		pedido.confirmarPedido(100);
		
		request.getRequestDispatcher("carrito.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
