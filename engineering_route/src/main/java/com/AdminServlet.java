package com;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        // Forward the request to admin.html
        request.getRequestDispatcher("/admin.html").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Handle POST requests here
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Example of handling a simple response
        try (PrintWriter out = response.getWriter()) {
            out.print("{\"status\":\"success\",\"message\":\"Admin operation completed\"}");
        }
    }
}
