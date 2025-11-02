package com.bookstore.controller;

import com.bookstore.model.CartItem;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/PaymentServlet")
public class PaymentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        double totalAmount = 0;
        for (CartItem item : cart) {
            totalAmount += item.getTotalPrice();
        }

        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("orderId", System.currentTimeMillis()); // simple fake order id
        session.removeAttribute("cart"); // clear cart after payment
        request.getRequestDispatcher("confirmation.jsp").forward(request, response);
    }
}
