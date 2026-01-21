package Controller;

import DAO.DepartmentDAO;
import Model.Department;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/departments/*")
public class AdminDepartmentController extends HttpServlet {
    
	private static final long serialVersionUID = 1L;
	private DepartmentDAO departmentDAO;

    @Override
    public void init() throws ServletException {
        departmentDAO = new DepartmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || "/".equals(action) || "/list".equals(action)) {
                // List all departments
                List<Department> departments = departmentDAO.getAllDepartments();
                request.setAttribute("departments", departments);
                request.getRequestDispatcher("/views/admin/departments/departmentDashboard.jsp").forward(request, response);
            } else if ("/add".equals(action)) {
                // Show add department form
                request.setAttribute("formAction", "add");
                request.getRequestDispatcher("/views/admin/departments/departmentDashboard.jsp").forward(request, response);
            } else if ("/edit".equals(action)) {
                // Show edit department form
                int departmentId = Integer.parseInt(request.getParameter("id"));
                Department department = departmentDAO.getDepartmentById(departmentId);
                request.setAttribute("editDepartment", department);
                request.setAttribute("formAction", "edit");
                request.getRequestDispatcher("/views/admin/departments/departmentDashboard.jsp").forward(request, response);
            } else if ("/view".equals(action)) {
                // View department details
                int departmentId = Integer.parseInt(request.getParameter("id"));
                Department department = departmentDAO.getDepartmentById(departmentId);
                request.setAttribute("viewDepartment", department);
                request.setAttribute("formAction", "view");
                request.getRequestDispatcher("/views/admin/departments/departmentDashboard.jsp").forward(request, response);
            } else if ("/delete".equals(action)) {
                // Delete department
                int departmentId = Integer.parseInt(request.getParameter("id"));
                departmentDAO.deleteDepartment(departmentId);
                response.sendRedirect(request.getContextPath() + "/admin/departments");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling department operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/departments/departmentDashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if ("/add".equals(action)) {
                // Add department
                String name = request.getParameter("name");
                String description = request.getParameter("description");
                Department department = new Department(name, description);
                departmentDAO.addDepartment(department);
                response.sendRedirect(request.getContextPath() + "/admin/departments");
            } else if ("/edit".equals(action)) {
                // Edit department
                int departmentId = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String description = request.getParameter("description");
                Department department = departmentDAO.getDepartmentById(departmentId);
                department.setName(name);
                department.setDescription(description);
                departmentDAO.updateDepartment(department);
                response.sendRedirect(request.getContextPath() + "/admin/departments");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling department operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/departments/departmentDashboard.jsp").forward(request, response);
        }
    }
} 