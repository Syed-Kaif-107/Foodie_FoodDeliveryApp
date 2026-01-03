package com.foodie.servlet;

import java.io.IOException;
import com.foodie.daoimp.menudaoimp;
import com.foodie.model.cart;
import com.foodie.model.cartItems;
import com.foodie.model.menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartservlet")
public class cartservlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        
        cart cart1 = (cart) session.getAttribute("cart");
        Integer oldrestaurantid = (Integer) session.getAttribute("oldrestaurantid");

        String resIdParam = req.getParameter("restaurantid");
        Integer currentRequestId = null;
        try {
            if (resIdParam != null) {
                currentRequestId = Integer.parseInt(resIdParam);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        if (cart1 == null) {
            cart1 = new cart();
            session.setAttribute("cart", cart1);
        }

        if (currentRequestId != null) {
            if (oldrestaurantid != null && !oldrestaurantid.equals(currentRequestId)) {
                cart1 = new cart(); 
                session.setAttribute("cart", cart1);
            }
            session.setAttribute("oldrestaurantid", currentRequestId);
        }

        if (currentRequestId != null) {
            session.setAttribute("oldrestaurantid", currentRequestId);
        }

        String action = req.getParameter("action");
        if ("add".equals(action)) {
            additemtocart(req, cart1);
        } else if ("update".equals(action)) {
            updateitemtocart(req, cart1);
        } else if ("delete".equals(action)) {
            deleteitemofcart(req, cart1);
        }

        resp.sendRedirect("cart.jsp");
    }

    private void additemtocart(HttpServletRequest req, cart cart1) {
        try {
            String idStr = req.getParameter("itemid");
            String qtyStr = req.getParameter("quantity");
            
            if (idStr == null || qtyStr == null) return;

            int menuid = Integer.parseInt(idStr.trim());
            int quantity = Integer.parseInt(qtyStr.trim());

            menudaoimp dao = new menudaoimp();
            menu me = dao.getallmenuid(menuid);

            if (me != null) {
                String rawPrice = me.getPrice().replaceAll("[^\\d.]", ""); 
                int price = (int) Double.parseDouble(rawPrice);
                
                cartItems item = new cartItems(menuid, me.getItemname(), quantity, price);
                cart1.add(item);
                System.out.println("SUCCESS: Item added to session cart.");
            } else {
                System.out.println("ERROR: Database returned NO menu item for ID: " + menuid);
            }
        } catch (Exception e) {
            System.out.println("EXCEPTION in Servlet: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void updateitemtocart(HttpServletRequest req, cart cart1) {
        try {
            int itemid = Integer.parseInt(req.getParameter("itemid"));
            int quantity = Integer.parseInt(req.getParameter("quantity"));
            cart1.update(itemid, quantity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteitemofcart(HttpServletRequest req, cart cart1) {
        try {
            int itemid = Integer.parseInt(req.getParameter("itemid"));
            cart1.remove(itemid);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}