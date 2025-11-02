<%@ page import="java.util.*, com.bookshop.model.Book" %>
<html>
<head>
    <title>Book Catalogue</title>
    <style>
        table { width: 60%; margin: auto; border-collapse: collapse; }
        th, td { border: 1px solid black; padding: 10px; text-align: center; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>
<h2 style="text-align:center;">Book Catalogue</h2>
<table>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Author</th>
        <th>Price</th>
    </tr>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
    if(books == null || books.isEmpty()) {
%>
    <tr><td colspan="4">No books available.</td></tr>
<%
    } else {
        for(Book b : books) {
%>
    <tr>
        <td><%= b.getId() %></td>
        <td><%= b.getTitle() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getPrice() %></td>
    </tr>
<%
        }
    }
%>
</table>
</body>
</html>
