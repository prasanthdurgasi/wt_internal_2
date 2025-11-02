package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Home_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>AMAZON Bookstore - Home</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"styles/style1.css\">\n");
      out.write("    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <!-- Top Header -->\n");
      out.write("    <header class=\"amazon-header d-flex align-items-center justify-content-between px-3 py-2\">\n");
      out.write("        <div class=\"brand-name\">Amazon</div>\n");
      out.write("        <form class=\"d-flex amazon-search\" action=\"SearchServlet\" method=\"get\">\n");
      out.write("            <input class=\"form-control rounded-0\" type=\"search\" name=\"query\" placeholder=\"Search Amazon.in\">\n");
      out.write("            <button class=\"btn btn-warning rounded-0 px-3\" type=\"submit\">\n");
      out.write("                <img src=\"https://img.icons8.com/ios-filled/20/000000/search--v1.png\"/>\n");
      out.write("            </button>\n");
      out.write("        </form>\n");
      out.write("        <a href=\"cart.jsp\" class=\"cart-link text-white text-decoration-none d-flex align-items-center\">\n");
      out.write("            <img src=\"https://img.icons8.com/material-rounded/24/ffffff/shopping-cart.png\" alt=\"Cart\">\n");
      out.write("        </a>\n");
      out.write("    </header>\n");
      out.write("\n");
      out.write("    <!-- Navigation Bar -->\n");
      out.write("    <nav class=\"sub-nav\">\n");
      out.write("        <a href=\"Home.jsp\">Home</a>\n");
      out.write("        <a href=\"register.jsp\">Register</a>\n");
      out.write("        <a href=\"login.jsp\">Login</a>\n");
      out.write("        <a href=\"catalog.jsp\">Books Catalog</a>\n");
      out.write("        <a href=\"cart.jsp\">Shopping Cart</a>\n");
      out.write("    </nav>\n");
      out.write("\n");
      out.write("    <!-- Carousel -->\n");
      out.write("    <main class=\"container-fluid p-0\">\n");
      out.write("        <div id=\"carouselExampleIndicators\" class=\"carousel slide\" data-bs-ride=\"carousel\">\n");
      out.write("            <div class=\"carousel-inner\">\n");
      out.write("                <div class=\"carousel-item active\">\n");
      out.write("                    <img src=\"https://images-na.ssl-images-amazon.com/images/G/31/img21/Fashion/Event/Jupiter_21/Wave1/AF_Page/PCheaders_1500x400/main-pc-header-without-prime._CB639979085_.jpg\" class=\"d-block w-100\" alt=\"Banner 1\">\n");
      out.write("                </div>\n");
      out.write("                <div class=\"carousel-item\">\n");
      out.write("                    <img src=\"https://www.india.com/wp-content/uploads/2023/07/amazon-poster.jpg\" class=\"d-block w-100\" alt=\"Banner 2\">\n");
      out.write("                </div>\n");
      out.write("                <div class=\"carousel-item\">\n");
      out.write("                    <img src=\"https://cdn.zeebiz.com/sites/default/files/2017/09/20/23943-amazon-official-website.jpg?im=FitAndFill=(1200,900)\" class=\"d-block w-100\" alt=\"Banner 3\">\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("            <button class=\"carousel-control-prev\" type=\"button\" data-bs-target=\"#carouselExampleIndicators\" data-bs-slide=\"prev\">\n");
      out.write("                <span class=\"carousel-control-prev-icon\"></span>\n");
      out.write("            </button>\n");
      out.write("            <button class=\"carousel-control-next\" type=\"button\" data-bs-target=\"#carouselExampleIndicators\" data-bs-slide=\"next\">\n");
      out.write("                <span class=\"carousel-control-next-icon\"></span>\n");
      out.write("            </button>\n");
      out.write("        </div>\n");
      out.write("    </main>\n");
      out.write("\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <footer class=\"bg-dark text-white text-center p-3\">\n");
      out.write("        <p>&copy; 2025 AMAZON Bookstore</p>\n");
      out.write("    </footer>\n");
      out.write("\n");
      out.write("    <script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js\"></script>\n");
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
