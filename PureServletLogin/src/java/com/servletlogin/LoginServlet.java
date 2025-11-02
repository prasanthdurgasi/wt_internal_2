package com.servletlogin;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE username=?");
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPass = rs.getString("password");
                String fullname = rs.getString("fullname");

                if (password.equals(dbPass)) {
                    HttpSession session = request.getSession();
                    session.setAttribute("fullname", fullname);
                    response.sendRedirect("welcome");
                } else {
                    response.sendRedirect("passwordMismatch");
                }
            } else {
                // Username not found → redirect to registration form
                request.setAttribute("uname", username);
                RequestDispatcher rd = request.getRequestDispatcher("register.html");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
