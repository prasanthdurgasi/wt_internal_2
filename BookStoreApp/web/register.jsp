<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <link rel="stylesheet" href="styles/style2.css">
</head>
<body>
<header><h1>Register</h1></header>
<div class="auth-container">
    <form action="RegisterServlet" method="post">
        <label>Full Name:</label>
        <input type="text" name="fullName" required>

        <label>Email:</label>
        <input type="email" name="email" required>

        <label>Mobile No:</label>
        <input type="text" name="mobile" required>

        <label>Password:</label>
        <input type="password" name="password" required>

        <label>Confirm Password:</label>
        <input type="password" name="confirmPassword" required>

        <input type="submit" value="Register" class="btn">
    </form>
    <a href="Home.jsp" class="back-btn">Back to Home</a>
</div>
<footer><p>&copy; 2025 Online Bookstore</p></footer>
</body>
</html>
