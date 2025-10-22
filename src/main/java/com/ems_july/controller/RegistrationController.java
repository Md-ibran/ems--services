package com.ems_july.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.ems_july.model.DBServiceImpl;


@WebServlet("/reg")
public class RegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public RegistrationController() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/registration.jsp");
		rd.forward(req, resp);
		
	}

	
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name= req.getParameter("name");
		String course = req.getParameter("course");
		String email = req.getParameter("email");
		String mobile = req.getParameter("mobile");
		
		
		
		
		//session object being accessed
		HttpSession session = req.getSession(false);
		
		
		//using session object 
		DBServiceImpl service = new DBServiceImpl();
		service.connectDB();
		int userId = service.getUserByEmail((String)session.getAttribute("email"));
		
		
		service.saveRegistration(name, course, email, mobile, userId);
		
	}

}
