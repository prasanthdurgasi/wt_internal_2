<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Profile</title>
    <link rel="stylesheet" href="styles/style2.css">
</head>
<body>
<h1>Your Profile</h1>
<p>Name: ${sessionScope.user.fullName}</p>
<p>Email: ${sessionScope.user.email}</p>
<p>Address: ${sessionScope.user.address}</p>
<a href="Home.jsp">Back to Home</a>
</body>
</html>
