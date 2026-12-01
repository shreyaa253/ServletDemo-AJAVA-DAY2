
package com.example;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/adminpage")
public class AdminDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        String admin = (String) session.getAttribute("adminUser");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<body style='text-align:center;background:#e8f5e9;font-family:Arial;padding:40px;'>");

        out.println("<h1>🎉 Admin Dashboard</h1>");
        out.println("<h2>Welcome, " + admin + "!</h2>");
        out.println("<h3>Access Granted Successfully</h3>");

        out.println("</body>");
    }
}

