import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/AgeCheckServlet")   // 👈 this defines the URL
public class AgeCheckServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("username");
        int age = Integer.parseInt(req.getParameter("age"));

        out.println("<html><body style='font-family:Arial; text-align:center; margin-top:50px;'>");
        if (age < 18) {
            out.println("<h2 style='color:red;'>Hello " + name + 
                        ", you are not authorized to visit this site.</h2>");
        } else {
            out.println("<h2 style='color:green;'>Welcome " + name + " to this site!</h2>");
        }
        out.println("</body></html>");
    }
}
