package com.ejemplo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.ejemplo.builders.PedidoBuilder;
import com.ejemplo.domain.Carrito;
import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.Pedido;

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
		String nombre = request.getParameter("NOMBRE");
		String email = request.getParameter("EMAIL");
		String direccion = request.getParameter("DIRECCION");
		String metodoPago = request.getParameter("METODO_PAGO");
		String observaciones = request.getParameter("OBSERVACIONES");

		Cliente cliente = new Cliente(nombre, email);

		HttpSession session = request.getSession();
		Carrito carrito = (Carrito) session.getAttribute("CARRITO");

		Pedido pedido = new PedidoBuilder()
		        .conCliente(cliente)
		        .conLineas(carrito.getLineas())
		        .conDireccionEnvio(direccion)
		        .conMetodoPago(metodoPago)
		        .conObservaciones(observaciones)
		        .conEstado("CONFIRMADO")
		        .construir();

		request.setAttribute("PEDIDO", pedido);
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
