
package com.example;


import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/cartpage")
public class ShoppingCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        String user = (String) session.getAttribute("user");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<body style='text-align:center;background:#fff0f5;font-family:Arial;padding:40px;'>");

        out.println("<h1> Shopping Cart</h1>");
        out.println("<h2>Welcome " + user + "!</h2>");
        out.println("<p>Your cart is ready.</p>");

        out.println("<a href='checkoutpage'>Proceed to Checkout</a>");

        out.println("</body>");
    }
}
