package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/info")

public class InfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h2>Request Information</h2>");

        out.println("<p>Method: " + req.getMethod() + "</p>");

        out.println("<p>URI: " + req.getRequestURI() + "</p>");

        out.println("<p>Browser: " +
                    req.getHeader("User-Agent") + "</p>");

        out.println("<p>Client IP: " +
                    req.getRemoteAddr() + "</p>");

        out.println("<p>Name parameter: " +
                    req.getParameter("name") + "</p>");

        out.println("</body></html>");
    }
}
