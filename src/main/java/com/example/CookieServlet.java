
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h2>Cookie Handling Example</h2>");

        // Create and send cookie
        Cookie c = new Cookie("username", "asha");

        c.setMaxAge(7 * 24 * 60 * 60);

        c.setPath("/");

        c.setHttpOnly(true);

        resp.addCookie(c);

        out.println("<p>Cookie created successfully!</p>");

        // Read cookies
        Cookie[] cookies = req.getCookies();

        out.println("<h3>Reading Cookie</h3>");

        if (cookies != null) {

            for (Cookie k : cookies) {

                if (k.getName().equals("username")) {

                    out.println("<p>Welcome back "
                            + k.getValue() + "</p>");
                }
            }

        } else {

            out.println("<p>No cookies found.</p>");
        }

        // Delete cookie
        out.println("<h3>Delete Cookie</h3>");

        out.println("<form action='deleteCookie' method='post'>");
        out.println("<input type='submit' value='Delete Cookie'>");
        out.println("</form>");

        out.println("</body></html>");
    }
}
