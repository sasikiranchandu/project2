package com.controller;

import java.io.IOException;

import com.dao.Daoclass;
import com.model.Emploe;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class Logincontroller
 */
@WebServlet("/Logincontroller")
public class Logincontroller extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String idStr = request.getParameter("eid"); // Always String first
		int id = Integer.parseInt(idStr);
		String password = request.getParameter("password");
		Emploe e1 = new Emploe();
		e1.setEid(id);
		e1.setPassword(password);
		Daoclass d = new Daoclass();

		Emploe emp = d.getidbyuser(e1);
		if (emp != null) {
			HttpSession session = request.getSession();
			session.setAttribute("emp", emp.getEname());
			RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
			rd.forward(request, response);

		} else {

			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		}
	}

}
