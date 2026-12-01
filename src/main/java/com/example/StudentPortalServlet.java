
package com.example;


import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/listener")
public class StudentPortalServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession();

        String name = req.getParameter("name");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<body style='text-align:center;background:#e6f7ff;font-family:Arial;padding:40px;'>");

        out.println("<h1>🎓 Student Portal</h1>");
        out.println("<h2>Welcome " + name + "!</h2>");
        out.println("<h3>Session Created Successfully!</h3>");

        out.println("</body>");
    }
}

