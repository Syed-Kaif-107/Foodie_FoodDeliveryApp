package com.foodie.servlet;

import java.io.IOException;
import java.util.List;

import com.foodie.daoimp.restaurantdaoimp;
import com.foodie.model.restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant")
public class restaurantservlet3 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        restaurantdaoimp dao = new restaurantdaoimp();
        List<restaurant> allRestaurant = dao.getAllRestaurant();

        // IMPORTANT: set attribute even if empty
        req.setAttribute("AllRestaurant", allRestaurant);

        RequestDispatcher rd = req.getRequestDispatcher("restaurant.jsp");
        rd.forward(req, resp);
    }
}
