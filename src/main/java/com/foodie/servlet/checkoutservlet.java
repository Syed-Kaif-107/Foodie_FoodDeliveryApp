package com.foodie.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.foodie.daoimp.orderitemdaiimp;
import com.foodie.daoimp.ordersdaoimp;
import com.foodie.model.cart;
import com.foodie.model.cartItems;
import com.foodie.model.orderitems;
import com.foodie.model.orders;
import com.foodie.model.registration;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class checkoutservlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 
		HttpSession session = req.getSession();
		registration msg = (registration) session.getAttribute("register");
		cart cart1 = (cart)session.getAttribute("cart");
		String address = req.getParameter("address");
		String payment = req.getParameter("payment");
		
		
		Integer restaurantid = (Integer)session.getAttribute("oldrestaurantid");
		if(msg==null)
		{
			RequestDispatcher res = req.getRequestDispatcher("login.html");
			res.forward(req, resp);
		}
		
		if(cart1!=null && msg!=null&&  !cart1.getItems().isEmpty() )
		{
			orders or = new orders();
			or.setUserid(msg.getUserid());
			or.setRestaurantid(restaurantid);
			or.setOrder_date(new Timestamp(System.currentTimeMillis()));
			or.setAddress(address);
			or.setPayment(payment);
			double totalamount = 0.0;
			
			
			for ( cartItems item : cart1.getItems().values()) {
				totalamount = totalamount+item.getQuantity()*item.getItemprice();
			}
			
			or.setTotal_amount(totalamount);
			ordersdaoimp orders = new ordersdaoimp();
			int orderid = orders.addorders(or);
			for ( cartItems item : cart1.getItems().values()) {
				int itemid = item.getItemid();
				int quantity = item.getQuantity();
				String itemname = item.getItemname();
				
				orderitems orit = new orderitems();
				orit.setOrderid(orderid);
				orit.setMenuid(itemid);
				orit.setQuantity(quantity);
				orit.setTotalprice(totalamount);
				orit.setItemname(itemname);
				orderitemdaiimp orderitemdaiimp = new orderitemdaiimp();
				int addorderitems = orderitemdaiimp.addorderitems(orit);
			
			}
		
			session.removeAttribute("cart");
			session.removeAttribute("oldrestaurantid");
			resp.sendRedirect("orderconfirm.jsp");
			
		}else {
			resp.sendRedirect("cart.jsp");
		}

		
	}
}
