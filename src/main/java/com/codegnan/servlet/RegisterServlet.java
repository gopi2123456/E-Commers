package com.codegnan.servlet;



import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.userdao.UserDao;
import com.codegnan.userdao.UserDaoImpl;
import com.codegnan.userdto.UserDto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDao userDAO = new UserDaoImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        // Get input values
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String mobile = req.getParameter("mobile");
        String address = req.getParameter("address");

        // Validation list
        List<String> errors = new ArrayList<>();

        // Basic validations
        if (name == null || name.trim().isEmpty())
            errors.add("Name is required.");

        if (email == null || email.trim().isEmpty())
            errors.add("Email is required.");

        if (password == null || password.trim().isEmpty())
            errors.add("Password is required.");

        // Check if email already exists
        if (userDAO.existsByEmail(email)) {
            errors.add("Email already registered. Try another.");
        }

        // If validation fails → show register page again
        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);

            UserDto dto = new UserDto();
            dto.setName(name);
            dto.setEmail(email);
            dto.setMobile(mobile);
            dto.setAddress(address);
            req.setAttribute("user", dto);

            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        // Create DTO
        UserDto user = new UserDto();
        user.setName(name.trim());
        user.setEmail(email.trim());
        user.setPassword(password.trim());  // (later we can hash)
        user.setMobile(mobile);
        user.setAddress(address);

        // Save user
        int result = userDAO.register(user);

        if (result > 0) {
            // Registration success → redirect to login page
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
        } else {
            // Failure → send error back
            errors.add("Registration failed. Please try again.");

            req.setAttribute("errors", errors);
            req.setAttribute("user", user);

            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
