package com.loginapp;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String fullname = request.getParameter("fullname");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO users VALUES (?,?,?)");
            ps.setString(1, username);
            ps.setString(2, fullname);
            ps.setString(3, password);
            ps.executeUpdate();

            out.println("<h3>Registration Successful!</h3>");
            out.println("<a href='login.jsp'>Login Here</a>");
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
