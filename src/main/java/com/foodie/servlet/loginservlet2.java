package com.foodie.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import com.foodie.daoimp.registrationdaoimp;
import com.foodie.model.registration;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/servlet2")
public class loginservlet2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String email = req.getParameter("email");
        String password = req.getParameter("password");
       
        
        // 1. Initialize Session to track individual user attempts
        HttpSession session = req.getSession();
        Integer attempts = (Integer) session.getAttribute("attempts");
        
        // If it's the first time the user is trying, set attempts to 3
        if (attempts == null) {
            attempts = 3;
        }

        registrationdaoimp regimp = new registrationdaoimp();
        registration msg = regimp.GetUser(email);
        
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // 2. Check if the account is already locked before processing
        if (attempts <= 0) {
            out.println("<div style='text-align:center; margin-top:50px;'>");
            out.println("<h3 style='color:red; font-family:Arial;'>Account Locked. Too many failed attempts.</h3>");
            out.println("<p style='color:gray;'>Please restart your browser or contact support.</p>");
            out.println("</div>");
            return; 
        }

        // 3. Validation Logic
        if (msg != null && msg.getEmail().equals(email) && msg.getPassword().equals(password)) {
        		
        	
        	session.setAttribute("register", msg);
            session.setAttribute("attempts", 3);
            resp.sendRedirect("restaurant");
       
            
        } else {
            // Login Failed: Reduce attempts and update session
            attempts--;
            session.setAttribute("attempts", attempts);
            
            out.println("<div style='text-align:center; padding: 20px; font-family: Arial;'>");
            
            if (attempts > 0) {
                out.println("<h3 style='color: #ff4757;'>Invalid email or password!</h3>");
                out.println("<p style='color: #ff4757;'>You have <strong>" + attempts + "</strong> attempts remaining.</p>");
                
                // Show the login form again so they don't see a blank page
                RequestDispatcher rd = req.getRequestDispatcher("login.html");
                rd.include(req, resp);
            } else {
                out.println("<h3 style='color:red;'>Access Denied. Your account has been locked.</h3>");
                out.println("<a href='login.html' style='color:#ff4757;'>Try again later</a>");
            }
            
            out.println("</div>");
        }
    }
}