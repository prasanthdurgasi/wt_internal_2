package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE html>  \n");
      out.write("<html lang=\"en\">  \n");
      out.write("<head>  \n");
      out.write("    <meta charset=\"UTF-8\">  \n");
      out.write("    <title>City Distance</title>  \n");
      out.write("    \n");
      out.write("    <!-- CSS Styles -->\n");
      out.write("    <style>         \n");
      out.write("        body {  \n");
      out.write("            font-family: Arial, sans-serif;  \n");
      out.write("            background: linear-gradient(135deg, #4c6ef5, #15aabf);  \n");
      out.write("            display: flex;  \n");
      out.write("            justify-content: center;  \n");
      out.write("            align-items: center;  \n");
      out.write("            height: 100vh;  \n");
      out.write("            margin: 0;  \n");
      out.write("        }  \n");
      out.write("\n");
      out.write("        .container {  \n");
      out.write("            background: #fff;  \n");
      out.write("            padding: 30px;  \n");
      out.write("            width: 400px;  \n");
      out.write("            text-align: center;  \n");
      out.write("            border-radius: 12px;  \n");
      out.write("            box-shadow: 0 8px 20px rgba(0,0,0,0.2);  \n");
      out.write("        }  \n");
      out.write("\n");
      out.write("        h2 {  \n");
      out.write("            color: #0b7285;  \n");
      out.write("            margin-bottom: 20px;  \n");
      out.write("        }  \n");
      out.write("\n");
      out.write("        input {  \n");
      out.write("            width: 90%;  \n");
      out.write("            padding: 10px;  \n");
      out.write("            margin: 8px 0;  \n");
      out.write("            border: 2px solid #ced4da;  \n");
      out.write("            border-radius: 6px;  \n");
      out.write("        }  \n");
      out.write("\n");
      out.write("        button {  \n");
      out.write("            width: 95%;  \n");
      out.write("            padding: 12px;  \n");
      out.write("            background: #0b7285;  \n");
      out.write("            border: none;  \n");
      out.write("            color: #fff;  \n");
      out.write("            font-size: 16px;  \n");
      out.write("            border-radius: 6px;  \n");
      out.write("            cursor: pointer;  \n");
      out.write("            margin-top: 10px;  \n");
      out.write("            transition: 0.3s;  \n");
      out.write("        }  \n");
      out.write("\n");
      out.write("        button:hover {  \n");
      out.write("            background: #0994a9;  \n");
      out.write("        }  \n");
      out.write("\n");
      out.write("        /* Modified result box to black & white */\n");
      out.write("        .result-box {  \n");
      out.write("            margin-top: 20px;  \n");
      out.write("            background: #ffffff;     /* white background */  \n");
      out.write("            padding: 15px;  \n");
      out.write("            border-left: 4px solid #000000;  /* black border */  \n");
      out.write("            border-radius: 6px;  \n");
      out.write("            font-weight: bold;  \n");
      out.write("            color: #000000;          /* black text */  \n");
      out.write("        }  \n");
      out.write("    </style>  \n");
      out.write("</head>  \n");
      out.write("\n");
      out.write("<body>  \n");
      out.write("    <div class=\"container\">  \n");
      out.write("        <h2>City Distance</h2>  \n");
      out.write("\n");
      out.write("        <!-- Form to input cities -->\n");
      out.write("        <form action=\"DistanceServlet\" method=\"post\">  \n");
      out.write("            <input type=\"text\" name=\"city1\" placeholder=\"Enter City 1\" required><br>  \n");
      out.write("            <input type=\"text\" name=\"city2\" placeholder=\"Enter City 2\" required><br>  \n");
      out.write("            <button type=\"submit\">Get Distance</button>  \n");
      out.write("        </form>  \n");
      out.write("\n");
      out.write("        <!-- JSP code to display result returned from servlet -->\n");
      out.write("        ");
   
            String result = (String) request.getAttribute("result");  
            if (result != null) {  
        
      out.write("  \n");
      out.write("            <div class=\"result-box\">  \n");
      out.write("                ");
      out.print( result );
      out.write("  \n");
      out.write("            </div>  \n");
      out.write("        ");
 } 
      out.write("  \n");
      out.write("    </div>  \n");
      out.write("</body>  \n");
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
