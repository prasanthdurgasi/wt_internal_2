package com.people;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.xml.parsers.*;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

public class XMLSearchServlet extends HttpServlet {

    private List<Map<String, String>> peopleList = new ArrayList<>();

    @Override
    public void init() throws ServletException {
        try {
            String xmlPath = getServletContext().getRealPath("/WEB-INF/people.xml");
            parseXML(xmlPath);
        } catch (Exception e) {
            throw new ServletException("Error loading XML: " + e.getMessage(), e);
        }
    }

    private void parseXML(String filePath) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser parser = factory.newSAXParser();

        parser.parse(new File(filePath), new DefaultHandler() {
            Map<String, String> person = null;
            StringBuilder data = null;

            @Override
            public void startElement(String uri, String localName, String qName, Attributes attributes) {
                if (qName.equalsIgnoreCase("person")) {
                    person = new HashMap<>();
                }
                data = new StringBuilder();
            }

            @Override
            public void characters(char[] ch, int start, int length) {
                data.append(new String(ch, start, length));
            }

            @Override
            public void endElement(String uri, String localName, String qName) {
                if (person != null) {
                    switch (qName.toLowerCase()) {
                        case "name": person.put("name", data.toString()); break;
                        case "mobile": person.put("mobile", data.toString()); break;
                        case "age": person.put("age", data.toString()); break;
                        case "place": person.put("place", data.toString()); break;
                        case "person": peopleList.add(person); break;
                    }
                }
            }
        });
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String field = req.getParameter("field");
        String value = req.getParameter("value");

        out.println("<html><body>");
        out.println("<h2>Search Results</h2>");
        out.println("<form action='XMLSearchServlet' method='get'>");
        out.println("Field: <input type='text' name='field' value='" + (field != null ? field : "") + "'><br><br>");
        out.println("Value: <input type='text' name='value' value='" + (value != null ? value : "") + "'><br><br>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form><hr>");

        if (field != null && value != null) {
            boolean found = false;
            out.println("<table border='1' cellpadding='6'><tr><th>Name</th><th>Mobile</th><th>Age</th><th>Place</th></tr>");
            for (Map<String, String> p : peopleList) {
                if (p.get(field) != null && p.get(field).equalsIgnoreCase(value)) {
                    out.println("<tr><td>" + p.get("name") + "</td><td>" +
                                p.get("mobile") + "</td><td>" +
                                p.get("age") + "</td><td>" +
                                p.get("place") + "</td></tr>");
                    found = true;
                }
            }
            out.println("</table>");
            if (!found)
                out.println("<p>No matching records found.</p>");
        }

        out.println("</body></html>");
    }
}
