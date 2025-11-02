<%
String uname = (String) request.getAttribute("uname");
%>
<!DOCTYPE html>
<html>
<head><title>Register</title></head>
<body>
<h2>New User Registration</h2>
<form action="register" method="post">
    Full Name: <input type="text" name="fullname" required><br><br>
    Username: <input type="text" name="username" value="<%= uname %>" required><br><br>
    Password: <input type="password" name="password" required><br><br>
    <input type="submit" value="Register">
</form>
</body>
</html>
