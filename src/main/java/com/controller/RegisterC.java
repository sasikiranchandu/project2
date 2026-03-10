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

/**
 * Servlet implementation class RegisterC
 */
@WebServlet("/RegisterC")
public class RegisterC extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String idStr = request.getParameter("eid"); // Always String first
		System.out.println("eid = " + request.getParameter("eid"));

		int id = Integer.parseInt(idStr); // Convert to int
		System.out.println(id);
		String password = request.getParameter("password");
		String ename = request.getParameter("ename");
		String a = request.getParameter("age");
		int age = Integer.parseInt(a);
		String mail = request.getParameter("email");
		Emploe e = new Emploe();
		e.setEid(id);
		e.setPassword(password);
		e.setEname(ename);
		e.setAge(age);
		e.setEmail(mail);

		Daoclass d = new Daoclass();
		String status = d.insertemp(e);
		if (status == "sucess") {
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);

		} else {
			RequestDispatcher r = request.getRequestDispatcher("index.jsp");
			r.forward(request, response);
		}
	}

}
