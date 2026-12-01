
package com.example;


import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/securelogin")
public class SecureLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if ("user".equals(username) && "1234".equals(password)) {

            HttpSession session = req.getSession();
            session.setAttribute("user", username);

            resp.sendRedirect("cartpage");

        } else {
            resp.sendRedirect("securelogin.html");
        }
    }
}
