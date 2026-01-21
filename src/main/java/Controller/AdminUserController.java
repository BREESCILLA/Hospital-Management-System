package Controller;

import DAO.UserDAO;
import Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users/*")
public class AdminUserController extends HttpServlet {
    
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || "/".equals(action) || "/list".equals(action)) {
                // List all users
                List<User> users = userDAO.getAllUsers();
                request.setAttribute("users", users);
                request.getRequestDispatcher("/views/admin/users/userDashboard.jsp").forward(request, response);
            } else if ("/add".equals(action)) {
                // Show add user form
                request.setAttribute("formAction", "add");
                request.getRequestDispatcher("/views/admin/users/userDashboard.jsp").forward(request, response);
            } else if ("/edit".equals(action)) {
                // Show edit user form
                int userId = Integer.parseInt(request.getParameter("id"));
                User user = userDAO.getUserById(userId);
                request.setAttribute("editUser", user);
                request.setAttribute("formAction", "edit");
                request.getRequestDispatcher("/views/admin/users/userDashboard.jsp").forward(request, response);
            } else if ("/view".equals(action)) {
                // View user details
                int userId = Integer.parseInt(request.getParameter("id"));
                User user = userDAO.getUserById(userId);
                request.setAttribute("viewUser", user);
                request.setAttribute("formAction", "view");
                request.getRequestDispatcher("/views/admin/users/userDashboard.jsp").forward(request, response);
            } else if ("/delete".equals(action)) {
                // Delete user
                int userId = Integer.parseInt(request.getParameter("id"));
                userDAO.deleteUser(userId);
                response.sendRedirect(request.getContextPath() + "/admin/users");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling user operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/users/userDashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if ("/add".equals(action)) {
                // Add user
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String role = request.getParameter("role");
                String phone = request.getParameter("phone");
                User user = new User(email, password, name, role, phone);
                userDAO.registerUser(user);
                response.sendRedirect(request.getContextPath() + "/admin/users");
            } else if ("/edit".equals(action)) {
                // Edit user
                int userId = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String role = request.getParameter("role");
                String phone = request.getParameter("phone");
                User user = new User(userId, email, password, name, role, phone, null);
                userDAO.updateUserProfile(user);
                response.sendRedirect(request.getContextPath() + "/admin/users");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling user operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/users/userDashboard.jsp").forward(request, response);
        }
    }
} 