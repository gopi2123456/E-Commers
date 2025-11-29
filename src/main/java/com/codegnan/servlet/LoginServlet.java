package com.codegnan.servlet;



import java.io.IOException;

import com.codegnan.userdao.UserDao;
import com.codegnan.userdao.UserDaoImpl;
import com.codegnan.userdto.UserDto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final UserDao userDAO = new UserDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Forward to login page (useful if user opens /login directly)
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String error = null;

        if (email == null || email.trim().isEmpty()) {
            error = "Email is required.";
        } else if (password == null || password.trim().isEmpty()) {
            error = "Password is required.";
        }

        if (error != null) {
            req.setAttribute("error", error);
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        // Authenticate via DAO (currently plaintext based)
        UserDto user = userDAO.login(email.trim(), password.trim());

        if (user != null) {
            // Remove password before storing in session for safety
            user.setPassword(null);

            HttpSession session = req.getSession();
            session.setAttribute("currentUser", user);

            // Optional: set session timeout in seconds (example: 30 minutes)
            session.setMaxInactiveInterval(30 * 60);

            // Redirect to products page or dashboard
            resp.sendRedirect(req.getContextPath() + "/products");
        } else {
            req.setAttribute("error", "Invalid email or password.");
            // Preserve entered email so user doesn't have to retype
            req.setAttribute("email", email);
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
