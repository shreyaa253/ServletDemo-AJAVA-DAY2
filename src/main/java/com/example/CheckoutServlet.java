
package com.example;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/checkoutpage")
public class CheckoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<body style='text-align:center;background:#e8f5e9;font-family:Arial;padding:40px;'>");

        out.println("<h1>✅ Checkout Page</h1>");
        out.println("<h2>Thank you, " + session.getAttribute("user") + "!</h2>");
        out.println("<p>You can proceed with your order.</p>");

        out.println("</body>");
    }
}
