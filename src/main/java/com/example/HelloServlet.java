
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class HelloServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {

        System.out.println("HelloServlet initialized!");

        ServletConfig config = getServletConfig();

        String greeting = config.getInitParameter("greeting");

        System.out.println("Greeting: " + greeting);
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        ServletContext context = getServletContext();

        String appName = context.getInitParameter("appName");

        out.println("<html><body>");

        out.println("<h1>Servlet Configuration Example</h1>");

        out.println("<h2>Welcome to " + appName + "</h2>");

        out.println("<p>Greeting: " +
                    getServletConfig().getInitParameter("greeting") +
                    "</p>");

        out.println("</body></html>");
    }
}
