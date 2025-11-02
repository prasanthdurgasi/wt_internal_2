package com.bookshop.controller;

import com.bookshop.model.Book;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;

public class BookControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // JDBC credentials
    private String jdbcURL = "jdbc:mysql://localhost:3306/bookshop?useSSL=false&serverTimezone=UTC";
    private String jdbcUsername = "root"; // change if needed
    private String jdbcPassword = "santhu"; // your MySQL password

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Book> booksList = new ArrayList<>();

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);

            // Create statement and execute query
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM books");

            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price")
                );
                booksList.add(b);
            }

            // Debug: print number of books fetched
            System.out.println("Books fetched: " + booksList.size());

        } catch (Exception e) {
            e.printStackTrace();
            // Optional: set error message for JSP
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
        } finally {
            // Close resources safely
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }

        // Forward the list (or error) to JSP
        request.setAttribute("books", booksList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }
}
