package com.ejemplo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ejemplo.domain.Producto;
import com.ejemplo.prototype.PrototipoProductoRegistry;

/**
 * Servlet implementation class CrearProductoServlet
 */
@WebServlet("/crearProducto")
public class CrearProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private PrototipoProductoRegistry registry = new PrototipoProductoRegistry();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CrearProductoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String tipo = request.getParameter("tipo");
        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        Producto producto = registry.crearProductoDesdePrototipo(tipo);

        if (producto == null) {
            request.setAttribute("error", "No existe ese prototipo de producto.");
            request.getRequestDispatcher("resultadoProducto.jsp").forward(request, response);
            return;
        }

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);

        request.setAttribute("producto", producto);
        request.getRequestDispatcher("resultadoProducto.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
