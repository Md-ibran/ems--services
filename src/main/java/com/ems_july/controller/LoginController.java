package com.ems_july.controller;

import java.io.IOException;

import com.ems_july.model.DBServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/verifyLogin")
public class LoginController extends HttpServlet {


	private static final long serialVersionUID = 1L;
	
	

	public LoginController() {
		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		super.doGet(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		DBServiceImpl service = new DBServiceImpl();
		service.connectDB();
		boolean status = service.verifyLogin(email, password);
		if(status) {
			HttpSession session = req.getSession(true);
			session.setAttribute("email", email);
			
			RequestDispatcher rd = req.getRequestDispatcher("WEB-INF/views/registration.jsp");
			rd.forward(req, resp);
			
		}else {
			req.setAttribute("error", "invalid username/password");
			RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
			rd.forward(req, resp);
		}
		
	}


}
