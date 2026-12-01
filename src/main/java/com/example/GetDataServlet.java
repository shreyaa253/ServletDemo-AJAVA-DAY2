
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/getdata")

public class GetDataServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // Retrieve request scope
        String msg = (String) request.getAttribute("msg");

        // Retrieve session scope
        String user = (String) request.getSession()
                                      .getAttribute("user");

        // Retrieve application scope
        Integer v = (Integer) getServletContext()
                               .getAttribute("visitors");

        out.println("<h2>Retrieved Servlet Data</h2>");

        out.println("<p>Request Scope: " + msg + "</p>");

        out.println("<p>Session Scope: " + user + "</p>");

        out.println("<p>Application Scope: " + v + "</p>");
    }
}
