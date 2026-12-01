
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/main")
public class MainServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>My Website</title>");

        out.println("<style>");
        out.println("body { margin: 0; font-family: Arial; }");

        out.println(".container {");
        out.println("  min-height: 100vh;");
        out.println("  display: flex;");
        out.println("  flex-direction: column;");
        out.println("}");

        out.println("main {");
        out.println("  flex: 1;");
        out.println("  padding: 20px;");
        out.println("}");

        out.println("header, footer {");
        out.println("  background-color: lightblue;");
        out.println("  padding: 15px;");
        out.println("  text-align: center;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");
        out.println("<div class='container'>");

        // Include header
        req.getRequestDispatcher("/header")
           .include(req, resp);

        // Main content
        out.println("<main>");
        out.println("<h2>Welcome to My Website</h2>");
        out.println("<p>This is the main page content.</p>");
        out.println("<p>Here you can add your website information.</p>");
        out.println("</main>");

        // Include footer
        req.getRequestDispatcher("/footer")
           .include(req, resp);

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
