package com.ejemplo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.ejemplo.datos.RepositorioDatos;
import com.ejemplo.domain.Carrito;
import com.ejemplo.domain.Producto;

/**
 * Servlet implementation class Carrito
 */
@WebServlet("/carrito")
public class CarritoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CarritoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int idProducto = Integer.parseInt(request.getParameter("ID_PRODUCTO"));
		int cantidad = Integer.parseInt(request.getParameter("CANTIDAD"));
		
		RepositorioDatos repo = RepositorioDatos.getInstancia();
		Producto producto = repo.buscarProductoPorId(idProducto);
		
		HttpSession sesion = request.getSession();
		Carrito carrito = (Carrito) sesion.getAttribute("CARRITO");
		
		if(carrito == null) {
			carrito = new Carrito();
			sesion.setAttribute("CARRITO", carrito);
		}
		
		carrito.agregarProducto(producto, cantidad);
		response.sendRedirect("catalogo");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
