package com.ems_july.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

import com.ems_july.model.DBServiceImpl;


@WebServlet("/deleteReg")
public class DeleteRegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public DeleteRegistrationController() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		
		DBServiceImpl service = new DBServiceImpl();
		service.connectDB();
		service.deleteRegistrationById(id);
		
		HttpSession session = req.getSession(false);
int userId = service.getUserByEmail((String)session.getAttribute("email"));
		
		ResultSet result = service.getRegistrationByUserId(userId);
		req.setAttribute("res", result);
		RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/list_registrations.jsp");
		rd.forward(req, resp);

	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
