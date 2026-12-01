package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        String name = req.getParameter("name");

        if (name != null) {
            session.setAttribute("studentName", name);
        }

        String student = (String) session.getAttribute("studentName");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        String url = resp.encodeURL("student");

        out.println("<body style='text-align:center;background:#e6f7ff;font-family:Arial;padding:40px;'>");

        out.println("<h1>Student Dashboard 🎓</h1>");

        out.println("<h2>Welcome, " + student + "!</h2>");

        out.println("<p>Your session is maintained using URL Rewriting.</p>");

        out.println("<a href='" + url + "'>Refresh Page</a>");

        out.println("</body>");
    }
}
