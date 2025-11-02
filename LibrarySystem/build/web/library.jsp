<%@ include file="db.jsp" %>
<%
String user = (String)session.getAttribute("htno");
if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
  <title>Library System</title>
  <style>
    body { font-family: Arial; background: #f9f9f9; text-align: center; }
    table { margin: 30px auto; border-collapse: collapse; width: 70%; }
    th, td { border: 1px solid #999; padding: 10px; }
    th { background-color: #007bff; color: white; }
    input[type=submit] { padding: 5px 10px; }
    .logout { margin-top: 20px; }
  </style>
</head>
<body>
  <h2>Welcome, <%=user%></h2>
  <h3>Library Books</h3>
  <table>
    <tr><th>Title</th><th>Copies</th><th>Action</th></tr>
    <%
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery("SELECT * FROM books");
    while(rs.next()){
    %>
    <tr>
      <td><%=rs.getString("title")%></td>
      <td><%=rs.getInt("copies")%></td>
      <td>
        <form action="updateBook.jsp" method="post">
          <input type="hidden" name="id" value="<%=rs.getInt("id")%>">
          <input type="submit" name="action" value="Issue">
          <input type="submit" name="action" value="Return">
        </form>
      </td>
    </tr>
    <%
    }
    con.close();
    %>
  </table>
  <div class="logout">
    <form action="login.jsp" method="post">
      <input type="submit" value="Logout">
    </form>
  </div>
</body>
</html>
