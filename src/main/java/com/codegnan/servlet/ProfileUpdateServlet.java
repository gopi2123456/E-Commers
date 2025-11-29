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
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile/update")
public class ProfileUpdateServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final UserDao userDAO = new UserDaoImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // Get current user from session
        UserDto currentUser = (UserDto) session.getAttribute("currentUser");

        // Read form fields
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");
        String address = req.getParameter("address");

        List<String> errors = new ArrayList<>();

        // Basic validation
        if (name == null || name.trim().isEmpty()) errors.add("Name is required.");
        if (email == null || email.trim().isEmpty()) errors.add("Email is required.");

        // If user changed email, ensure it's not taken by someone else
        if (errors.isEmpty()) {
            String trimmedEmail = email.trim();
            String currentEmail = currentUser.getEmail() != null ? currentUser.getEmail().trim() : "";
            if (!trimmedEmail.equalsIgnoreCase(currentEmail)) {
                if (userDAO.existsByEmail(trimmedEmail)) {
                    errors.add("Email is already in use by another account.");
                }
            }
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);

            // Keep entered values to re-populate form
            UserDto tmp = new UserDto();
            tmp.setId(currentUser.getId());
            tmp.setName(name);
            tmp.setEmail(email);
            tmp.setMobile(mobile);
            tmp.setAddress(address);
            req.setAttribute("user", tmp);

            req.getRequestDispatcher("profile.jsp").forward(req, resp);
            return;
        }

        // Build DTO to update (keep password unchanged)
        UserDto updated = new UserDto();
        updated.setId(currentUser.getId());
        updated.setName(name.trim());
        updated.setEmail(email.trim());
        updated.setMobile(mobile != null ? mobile.trim() : null);
        updated.setAddress(address != null ? address.trim() : null);
        updated.setPassword(currentUser.getPassword()); // keep existing password

        int result = userDAO.update(updated); // implement this in your DAO

        if (result > 0) {
            // Update session currentUser (but don't keep password)
            updated.setPassword(null);
            session.setAttribute("currentUser", updated);

            req.setAttribute("success", "Profile updated successfully.");
            req.getRequestDispatcher("profile.jsp").forward(req, resp);
        } else {
            errors.add("Failed to update profile. Please try again.");
            req.setAttribute("errors", errors);
            req.setAttribute("user", updated);
            req.getRequestDispatcher("profile.jsp").forward(req, resp);
        }
    }
}
