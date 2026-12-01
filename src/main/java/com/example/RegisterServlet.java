
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/register")

public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.sendRedirect("register.html");
        // Show the form if opened directly
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        // Getting form data
        String name = req.getParameter("name");

        String gender = req.getParameter("gender");

        String city = req.getParameter("city");

        String[] skills = req.getParameterValues("skill");

        // Displaying registration details
        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h2>Registration Details</h2>");

        out.println("<p>Name: " + name + "</p>");

        out.println("<p>Gender: " + gender + "</p>");

        out.println("<p>City: " + city + "</p>");

        out.println("<p>Skills: " +
            (skills == null ? "none" :
            String.join(", ", skills)) + "</p>");

        out.println("</body></html>");
    }
}
