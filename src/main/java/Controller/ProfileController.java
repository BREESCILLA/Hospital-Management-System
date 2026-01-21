package Controller;

import DAO.UserDAO;
import Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import Utils.PasswordUtil;
import java.sql.SQLException;

@WebServlet("/profile")
public class ProfileController extends HttpServlet {
    
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");
        request.setAttribute("user", user);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        // Add more fields as needed

        user.setName(name);
        user.setEmail(email);
        // Only update password if both fields are filled and match
        if (password != null && !password.isEmpty()) {
            if (password.equals(confirmPassword)) {
                // Hash the new password before saving
                user.setPassword(PasswordUtil.hashPassword(password));
            } else {
                request.setAttribute("error", "Passwords do not match.");
                request.setAttribute("user", user);
                request.getRequestDispatcher("/profile.jsp").forward(request, response);
                return;
            }
        }
        // If password is empty, do not change the user's password (keep the old one)

        // Set more fields as needed

        try {
            boolean updated = userDAO.updateUserProfile(user);
            if (updated) {
                session.setAttribute("user", user); // Update session user
                request.setAttribute("success", "Profile updated successfully.");
            } else {
                request.setAttribute("error", "Failed to update profile.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
        }
        request.setAttribute("user", user);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }
} 