import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

public class UserDetailsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String userId = request.getParameter("id");

        if (userId == null || userId.isEmpty()) {
            out.println("<p class='error'>Please enter a User ID.</p>");
            return;
        }

        try {
            String xmlFilePath = getServletContext().getRealPath("/WEB-INF/users.xml");
            File xmlFile = new File(xmlFilePath);

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList list = doc.getElementsByTagName("User");
            boolean found = false;

            for (int i = 0; i < list.getLength(); i++) {
                Node node = list.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;
                    String id = element.getElementsByTagName("Id").item(0).getTextContent();

                    if (id.equals(userId)) {
                        String name = element.getElementsByTagName("Name").item(0).getTextContent();
                        String email = element.getElementsByTagName("Email").item(0).getTextContent();
                        String phone = element.getElementsByTagName("Phone").item(0).getTextContent();

                        out.println("<div>");
                        out.println("<p><b>ID:</b> " + id + "</p>");
                        out.println("<p><b>Name:</b> " + name + "</p>");
                        out.println("<p><b>Email:</b> " + email + "</p>");
                        out.println("<p><b>Phone:</b> " + phone + "</p>");
                        out.println("</div>");
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                out.println("<p class='error'>No user found with ID: " + userId + "</p>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
