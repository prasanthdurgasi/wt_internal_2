package com.servletlogin;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PasswordMismatchServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h3 style='color:red;'>Password Mismatch! Try Again.</h3>");
        out.println("<a href='login.html'>Back to Login</a>");
    }
}
