<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
    <link rel="stylesheet" href="styles/style2.css">
</head>
<body>
<header><h1>Login</h1></header>
<div class="auth-container">
    <form action="LoginServlet" method="post">
        <label>Email:</label>
        <input type="email" name="email" required>

        <label>Password:</label>
        <input type="password" name="password" required>

        <input type="submit" value="Login" class="btn">
    </form>
    <a href="Home.jsp" class="back-btn">Back to Home</a>
</div>
<footer><p>&copy; 2025 Online Bookstore</p></footer>
</body>
</html>
