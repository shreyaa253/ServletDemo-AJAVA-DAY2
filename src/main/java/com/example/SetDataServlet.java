
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/setdata")

public class SetDataServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Request scope
        request.setAttribute("msg", "Hello from request");

        // Session scope
        request.getSession().setAttribute("user", "Shreya");

        // Application scope
        getServletContext().setAttribute("visitors", 100);

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<h2>Data Stored Successfully!</h2>");

        out.println("<p>Request attribute stored.</p>");
        out.println("<p>Session attribute stored.</p>");
        out.println("<p>Application attribute stored.</p>");

        out.println("<a href='getdata'>Click here to retrieve data</a>");
    }
}
