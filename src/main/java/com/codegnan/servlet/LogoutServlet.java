package com.codegnan.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

   
	private static final long serialVersionUID = 1L;

	
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false); // get session only if exists

        if (session != null) {
            session.invalidate(); // destroy session
        }

        // redirect to login page
        resp.sendRedirect(req.getContextPath() + "/login.jsp");
    }
}
