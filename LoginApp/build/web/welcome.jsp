<%
String fullname = (String) session.getAttribute("fullname");
%>
<!DOCTYPE html>
<html>
<head><title>Welcome</title></head>
<body>
<h2>Welcome, <%= fullname %>!</h2>
<a href="login.jsp">Logout</a>
</body>
</html>
