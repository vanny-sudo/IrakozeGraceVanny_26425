package com.auca.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        out.println("<html><body>");
        
        if (password.length() < 8) {
            out.println("<h2 style='color: red;'>Error: Password is too weak!</h2>");
            out.println("<p>Hello " + username + ", your password must be at least 8 characters long.</p>");
            out.println("<br><a href='login.html'>Go back to Login</a>");
        } else {
            out.println("<h2>Welcome " + username + "</h2>");
            out.println("<br><a href='send.html'>Go to Send Page</a>");
        }
        
        out.println("</body></html>");
    }
}