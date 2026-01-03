package com.foodie.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.foodie.daoimp.registrationdaoimp;
import com.foodie.model.registration;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class registerservlet1 extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username = req.getParameter("username");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String phone = req.getParameter("phone");
		String address = req.getParameter("address");
		String role = req.getParameter("role");
		
		registration reg = new registration(username, email, password, phone, address, role);
		registrationdaoimp regimp = new registrationdaoimp();
		int count = regimp.addUser(reg);
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		if(count==1)
		{
			out.println("<H1>Hello "+username+" You have Successfully Registered in Foodie!!</H1>");
		}else {
			out.println("<H1>Sorry "+username+" Unable to Register in Foodie!!</H1>");
		}
	}
}
