<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books Catalog - Online Bookstore</title>
    <link rel="stylesheet" href="styles/style6.css">
</head>
<body>
<header><h1>Books Catalog</h1></header>

<main>
    <section class="book-container">
        <c:forEach var="book" items="${bookList}">
            <div class="book-card">
                <img src="${book.coverUrl}" alt="${book.title}">
                <h3>${book.title}</h3>
                <p><strong>Author:</strong> ${book.author}</p>
                <p><strong>Price:</strong> ₹${book.price}</p>
                <form action="CartServlet" method="post">
                    <input type="hidden" name="bookId" value="${book.id}">
                    <input type="submit" value="Add to Cart" class="button-link">
                </form>
            </div>
        </c:forEach>
    </section>
</main>

<footer><p>&copy; 2025 Online Bookstore</p></footer>
<a href="Home.jsp" class="back-btn">Back to Home</a>
</body>
</html>
