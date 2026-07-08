package com.kce.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        // Read form values
        String user = request.getParameter("user");
        String password = request.getParameter("password");

        // Check for missing values
        if (user == null || password == null) {
            response.getWriter().println("<h2>Error: User name or Password is missing.</h2>");
            return;
        }

        // Admin Login
        if ("administrator@kce.ac.in".equalsIgnoreCase(user)) {

            if ("admin123".equals(password)) {

                RequestDispatcher rd = request.getRequestDispatcher("/AdminServlet");
                rd.forward(request, response);

            } else {

                response.getWriter().println("<h2>Invalid Admin Password!</h2>");

            }

        } else {

            // Normal User Login
            String name = user.split("@")[0];

            Cookie cookie = new Cookie("user", name);
            cookie.setMaxAge(60 * 60);
            response.addCookie(cookie);

            RequestDispatcher rd = request.getRequestDispatcher("/UserServlet");
            rd.forward(request, response);

        }
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}