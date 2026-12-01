
package com.example;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/admincheck")
public class AdminCheckServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        String admin = req.getParameter("admin");
        String password = req.getParameter("password");

        if ("admin".equals(admin) && "1234".equals(password)) {

            HttpSession session = req.getSession();
            session.setAttribute("adminUser", admin);

            resp.sendRedirect("adminpage");

        } else {
            resp.sendRedirect("adminlogin.html");
        }
    }
}
