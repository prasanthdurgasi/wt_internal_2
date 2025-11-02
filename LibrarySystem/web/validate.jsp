<%@ include file="db.jsp" %>
<%
String htno = request.getParameter("htno");
String pass = request.getParameter("password");

PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE htno=? AND password=?");
ps.setString(1, htno);
ps.setString(2, pass);
ResultSet rs = ps.executeQuery();

if(rs.next()){
    session.setAttribute("htno", htno);
    response.sendRedirect("library.jsp");
} else {
%>
    <h3 style="color:red; text-align:center;">Invalid HTNo or Password</h3>
    <jsp:include page="login.jsp" />
<%
}
con.close();
%>
