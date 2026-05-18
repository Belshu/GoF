package com.ejemplo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ejemplo.domain.Carrito;
import com.ejemplo.domain.Cliente;
import com.ejemplo.domain.factory.CreadorPedido;
import com.ejemplo.domain.factory.CreadorPedidoNormal;
import com.ejemplo.domain.factory.CreadorPedidoUrgente;
import com.ejemplo.domain.pedidos.Pedido;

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
		Carrito carrito = (Carrito) request.getSession().getAttribute("CARRITO");
		
		if(carrito == null || carrito.getLineas().isEmpty()) {
			request.setAttribute("ERROR", "No puedes confirmar un pedido con el carrito vacío.");
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
            return;
		}
		
		String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        String tipoPedido = request.getParameter("tipoPedido");

        Cliente cliente = new Cliente(nombre, email);
        
		CreadorPedido creador;
		String tipo = request.getParameter("TIPO_PEDIDO");
		
		if("urgente".equals(tipo)) {
			creador = new CreadorPedidoUrgente();
		} else {
			creador = new CreadorPedidoNormal();
		}
		
		Pedido pedido = creador.procesarPedido(cliente, carrito.getLineas());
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
