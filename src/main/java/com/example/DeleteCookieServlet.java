
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/deleteCookie")
public class DeleteCookieServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        Cookie del = new Cookie("username", "");

        del.setMaxAge(0);

        del.setPath("/");

        resp.addCookie(del);

        resp.setContentType("text/html;charset=UTF-8");

        resp.getWriter().println(
            "<h2>Cookie deleted successfully!</h2>"
        );

        resp.getWriter().println(
            "<a href='cookie'>Go Back</a>"
        );
    }
}
