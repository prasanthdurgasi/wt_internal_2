package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("  <title>Library Login</title>\n");
      out.write("  <style>\n");
      out.write("    body {\n");
      out.write("      font-family: Arial;\n");
      out.write("      background: #f0f4f8;\n");
      out.write("      text-align: center;\n");
      out.write("      margin-top: 100px;\n");
      out.write("    }\n");
      out.write("    form {\n");
      out.write("      background: #fff;\n");
      out.write("      padding: 30px;\n");
      out.write("      border-radius: 10px;\n");
      out.write("      display: inline-block;\n");
      out.write("      box-shadow: 0 0 10px #ccc;\n");
      out.write("    }\n");
      out.write("    input {\n");
      out.write("      margin: 10px;\n");
      out.write("      padding: 8px;\n");
      out.write("      width: 200px;\n");
      out.write("    }\n");
      out.write("    input[type=submit] {\n");
      out.write("      background: #007bff;\n");
      out.write("      color: white;\n");
      out.write("      border: none;\n");
      out.write("      cursor: pointer;\n");
      out.write("    }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("  <h2>Library Login</h2>\n");
      out.write("  <form action=\"validate.jsp\" method=\"post\">\n");
      out.write("    <input type=\"text\" name=\"htno\" placeholder=\"Enter HTNo\" required><br>\n");
      out.write("    <input type=\"password\" name=\"password\" placeholder=\"Enter Password\" required><br>\n");
      out.write("    <input type=\"submit\" value=\"Login\">\n");
      out.write("  </form>\n");
      out.write("</body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
