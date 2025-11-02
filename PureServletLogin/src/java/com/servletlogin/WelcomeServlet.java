package com.servletlogin;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class WelcomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        String fullname = (session != null) ? (String) session.getAttribute("fullname") : null;

        if (fullname != null) {
            out.println("<h2>Welcome, " + fullname + "!</h2>");
            out.println("<a href='login.html'>Logout</a>");
        } else {
            response.sendRedirect("login.html");
        }
    }
}
