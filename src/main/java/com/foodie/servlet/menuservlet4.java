package com.foodie.servlet;

import java.io.IOException;
import java.util.List;

import com.foodie.daoimp.menudaoimp;
import com.foodie.model.menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/menu")
public class menuservlet4 extends HttpServlet {
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int restaurantid = Integer.parseInt(req.getParameter("restaurantid"));
		menudaoimp mda = new menudaoimp();
		List<menu> getallmenu = mda.getallmenu(restaurantid);
		for (menu menu : getallmenu) {
			System.out.println(menu);
		}
		req.setAttribute("getallmenu", getallmenu);
		RequestDispatcher resu = req.getRequestDispatcher("menu.jsp");
		resu.forward(req, resp);
	}

}
