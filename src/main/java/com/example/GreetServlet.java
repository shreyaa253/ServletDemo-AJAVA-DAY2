package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/greet")

public class GreetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        ServletContext ctx = getServletContext();

        String app = ctx.getInitParameter("appName");

        out.println("<h2>ServletContext Example</h2>");

        out.println("<p>Application: " + app + "</p>");

        out.println("<p>Server: " +
                    ctx.getServerInfo() + "</p>");

        out.println("<p>Real path: " +
                    ctx.getRealPath("/") + "</p>");

        ctx.log("GreetServlet was called");
    }
}
