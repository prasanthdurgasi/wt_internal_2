import java.io.IOException;
import java.sql.*;  
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(urlPatterns = {"/DistanceServlet"})
public class DistanceServlet extends HttpServlet {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/citydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "santhu";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String city1 = request.getParameter("city1");
        String city2 = request.getParameter("city2");

        String resultMsg = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "SELECT distance_km FROM city_distances WHERE (city1=? AND city2=?) OR (city1=? AND city2=?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, city1);
            ps.setString(2, city2);
            ps.setString(3, city2);  
            ps.setString(4, city1);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int dist = rs.getInt("distance_km");
                resultMsg = "Distance between " + city1 + " and " + city2 + " is: " + dist + " km";
            } 
            else {
                resultMsg = " No distance data found for: " + city1 + " & " + city2;
            }

            con.close();
        } 
        catch (Exception e) {
            resultMsg = "Error: " + e.getMessage();
        }

        request.setAttribute("result", resultMsg);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
