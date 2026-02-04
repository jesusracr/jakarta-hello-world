package org.tesji.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.tesji.service.EmailService;
import org.tesji.service.HelloWorldService;
import org.tesji.service.HolaMundoServiceImpl;

/**
 * Servlet implementation class HolaMundoServlet
 */
@WebServlet("/HolaMundoServlet")
public class HolaMundoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// ✅ Agregado: instancia del service
	private HelloWorldService service = new HolaMundoServiceImpl();
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HolaMundoServlet() {
    	
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// TODO Auto-generated method stub
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		
		System.out.println("Nombre: " + name);
		System.out.println("Email: " + email);
		
		service.guardarSaludo(name, email);
		response.sendRedirect("index.jsp");
		
		EmailService.send(email, name);
	}

}
