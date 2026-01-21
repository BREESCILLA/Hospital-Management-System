package Controller;

import DAO.UserDAO;
import DAO.DoctorDAO;
import DAO.PatientDAO;
import DAO.AppointmentDAO;
import DAO.DepartmentDAO;
import Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
//import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminDashboardController extends HttpServlet {
   
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;
    private DoctorDAO doctorDAO;
    private PatientDAO patientDAO;
    private AppointmentDAO appointmentDAO;
    private DepartmentDAO departmentDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        doctorDAO = new DoctorDAO();
        patientDAO = new PatientDAO();
        appointmentDAO = new AppointmentDAO();
        departmentDAO = new DepartmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        User user = (User) session.getAttribute("user");
        
        if (user == null || !user.getRole().equals("admin")) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        // Optionally, check if user is admin
       
     //   if (!"admin".equals(user.getRole())) {
       //     response.sendRedirect(request.getContextPath() + "/Login.jsp");
      //      return;
     //   }

        try {
            // Fetch statistics or lists for dashboard
            int totalUsers = userDAO.getAllUsers().size();
            int totalDoctors = doctorDAO.getAllDoctors().size();
            int totalPatients = patientDAO.getAllPatients().size();
            int totalAppointments = appointmentDAO.getAllAppointments().size();
            int totalDepartments = departmentDAO.getAllDepartments().size();

            // Set attributes for the JSP
            request.setAttribute("totalUsers", totalUsers);
            request.setAttribute("totalDoctors", totalDoctors);
            request.setAttribute("totalPatients", totalPatients);
            request.setAttribute("totalAppointments", totalAppointments);
            request.setAttribute("totalDepartments", totalDepartments);

            // Forward to admin dashboard JSP
            request.getRequestDispatcher("/views/admin/dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while loading the admin dashboard");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }

        System.out.println("User: " + user);
        System.out.println("Role: " + (user != null ? user.getRole() : "null"));
    }
}
