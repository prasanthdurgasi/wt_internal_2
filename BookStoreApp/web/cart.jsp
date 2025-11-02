<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Shopping Cart</title>
    <link rel="stylesheet" href="styles/style5.css">
</head>
<body>
<header><h1>Your Shopping Cart</h1></header>

<main>
    <c:if test="${empty cart}">
        <p>Your cart is empty.</p>
    </c:if>
    <c:if test="${not empty cart}">
        <c:forEach var="item" items="${cart}">
            <div class="cart-item">
                <img src="${item.book.coverUrl}" alt="${item.book.title}">
                <div class="cart-details">
                    <h3>${item.book.title}</h3>
                    <p><strong>Author:</strong> ${item.book.author}</p>
                    <p><strong>Price:</strong> ₹${item.book.price}</p>
                    <p><strong>Quantity:</strong> ${item.quantity}</p>
                    <p><strong>Total:</strong> ₹${item.book.price * item.quantity}</p>
                    <a href="payment.jsp" class="button-link">Proceed to Payment</a>
                </div>
            </div>
        </c:forEach>
    </c:if>
</main>

<footer><p>&copy; 2025 Online Bookstore</p></footer>
<a href="Home.jsp" class="back-btn">Back to Home</a>
</body>
</html>
