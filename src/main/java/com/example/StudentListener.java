
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;

@WebListener
public class StudentListener implements
        ServletContextListener, HttpSessionListener {

    public void contextInitialized(ServletContextEvent e) {
        System.out.println("Student Portal Started!");
    }

    public void sessionCreated(HttpSessionEvent e) {
        System.out.println("New Student Visited!");

        ServletContext context =
                e.getSession().getServletContext();

        Integer count = (Integer) context.getAttribute("count");

        if (count == null) {
            count = 0;
        }

        context.setAttribute("count", count + 1);
    }

    public void sessionDestroyed(HttpSessionEvent e) {
        System.out.println("Student Session Ended!");
    }
}
