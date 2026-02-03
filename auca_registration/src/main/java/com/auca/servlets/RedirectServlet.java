package com.auca.servlets;

import java.io.IOException;
import java.net.URLEncoder;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RedirectServlet")
public class RedirectServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String searchQuery = request.getParameter("searchQuery");
        
        // URL encode the search query to handle special characters
        String encodedQuery = URLEncoder.encode(searchQuery, "UTF-8");
        
        // Redirect to Google search with the query
        response.sendRedirect("https://www.google.com/search?q=" + encodedQuery);
    }
}