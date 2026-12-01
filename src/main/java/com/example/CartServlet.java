
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        Integer count = (Integer) session.getAttribute("count");

        count = (count == null) ? 1 : count + 1;

        session.setAttribute("count", count);

        resp.sendRedirect("cart");
    }

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        Integer count = (Integer) session.getAttribute("count");

        if (count == null) {
            count = 0;
        }

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<body style='background:#f3e8ff;text-align:center;font-family:Arial;padding:40px;'>");

        out.println("<div style='background:white;padding:30px;border-radius:20px;max-width:350px;margin:auto;'>");

        out.println("<h1 style='color:#762bd8;'>🛒 My Cart</h1>");

        out.println("<h2>Total Items: " + count + "</h2>");

        out.println("<h3>Amount: ₹" + (count * 999) + "</h3>");

        out.println("<a href='shop.html'>Continue Shopping</a>");

        out.println("</div></body>");
    }
}
