<%@ include file="db.jsp" %>
<%
int id = Integer.parseInt(request.getParameter("id"));
String action = request.getParameter("action");

PreparedStatement ps = con.prepareStatement("SELECT copies FROM books WHERE id=?");
ps.setInt(1, id);
ResultSet rs = ps.executeQuery();

if(rs.next()){
    int copies = rs.getInt("copies");

    if(action.equals("Issue") && copies >= 2){
        copies--;
    } else if(action.equals("Return")){
        copies++;
    }

    PreparedStatement ps2 = con.prepareStatement("UPDATE books SET copies=? WHERE id=?");
    ps2.setInt(1, copies);
    ps2.setInt(2, id);
    ps2.executeUpdate();
}

response.sendRedirect("library.jsp");
con.close();
%>
