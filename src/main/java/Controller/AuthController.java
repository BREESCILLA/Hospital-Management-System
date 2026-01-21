package Controller;

import DAO.UserDAO;

import DAO.PatientDAO;
import DAO.DoctorDAO;
import DAO.DepartmentDAO;
import Model.User;
import Model.Patient;
import Model.Doctor;
import Model.Department;
import Utils.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/auth/*")
public class AuthController extends HttpServlet {
   
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;
    private PatientDAO patientDAO;
    private DoctorDAO doctorDAO;
    private DepartmentDAO departmentDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        patientDAO = new PatientDAO();
        doctorDAO = new DoctorDAO();
        departmentDAO = new DepartmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        
        if ("/showSignup".equals(action)|| "/showSignup/register".equals(action)) {
            try {
                // Load departments for doctor registration
                List<Department> departments = departmentDAO.getAllDepartments();
                request.setAttribute("departments", departments);
                request.getRequestDispatcher("/Signup.jsp").forward(request, response);
            } catch (SQLException e) {
                request.setAttribute("error", "Database error: " + e.getMessage());
                request.getRequestDispatcher("/Signup.jsp").forward(request, response);
            } catch (ClassNotFoundException e) {
                request.setAttribute("error", "System error: " + e.getMessage());
                request.getRequestDispatcher("/Signup.jsp").forward(request, response);
            }
        } else if ("/logout".equals(action)) {
            logoutUser(request, response);
        }
         else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        
        switch (action) {
            case "/showSignup/register":
                registerUser(request, response);
                break;
            case "/login":
                loginUser(request, response);
                break;
            case "/logout":
                logoutUser(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void registerUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String role = request.getParameter("role");
        String phone = request.getParameter("phone");

        try {
            // Check if user already exists
            if (userDAO.getUserByEmail(email) != null) {
                request.setAttribute("error", "Email already registered");
                try {
                    // Reload departments for the form
                    List<Department> departments = departmentDAO.getAllDepartments();
                    request.setAttribute("departments", departments);
                } catch (SQLException | ClassNotFoundException e) {
                    request.setAttribute("error", "Error loading departments: " + e.getMessage());
                }
                request.getRequestDispatcher("/Signup.jsp").forward(request, response);
                return;
            }

            // Hash password
            String hashedPassword = PasswordUtil.hashPassword(password);

            // Create new user
            User user = new User(email, hashedPassword, name, role, phone);
            int userId = userDAO.registerUser(user);
            user.setUserId(userId);

            if (userId > 0) {
                if ("patient".equals(role)) {
                    // Handle patient registration
                    String dateOfBirth = request.getParameter("dateOfBirth");
                    String gender = request.getParameter("gender");
                    String bloodGroup = request.getParameter("bloodGroup");
                    String address = request.getParameter("address");
                    String medicalHistory = request.getParameter("medicalHistory");
                    
                    Patient patient = new Patient();
                    patient.setUserId(user.getUserId());
                    patient.setDateOfBirth(Date.valueOf(dateOfBirth));
                    patient.setGender(gender);
                    patient.setBloodGroup(bloodGroup);
                    patient.setAddress(address);
                    patient.setMedicalHistory(medicalHistory);

                    if (!patientDAO.addPatient(patient)) {
                        userDAO.deleteUser(user.getUserId());
                        request.setAttribute("error", "Failed to create patient record");
                        try {
                            // Reload departments for the form
                            List<Department> departments = departmentDAO.getAllDepartments();
                            request.setAttribute("departments", departments);
                        } catch (SQLException | ClassNotFoundException e) {
                            request.setAttribute("error", "Error loading departments: " + e.getMessage());
                        }
                        request.getRequestDispatcher("/Signup.jsp").forward(request, response);
                        return;
                    }
                } else if ("doctor".equals(role)) {
                    // Handle doctor registration
                    int departmentId = Integer.parseInt(request.getParameter("departmentId"));
                    String specialization = request.getParameter("specialization");
                    String qualification = request.getParameter("qualification");
                    int experience = Integer.parseInt(request.getParameter("experience"));
                    double consultationFee = Double.parseDouble(request.getParameter("consultationFee"));

                    Doctor doctor = new Doctor();
                    doctor.setUserId(user.getUserId());
                    doctor.setDepartmentId(departmentId);
                    doctor.setSpecialization(specialization);
                    doctor.setQualification(qualification);
                    doctor.setExperience(experience);
                    doctor.setConsultationFee(consultationFee);

                    if (!doctorDAO.addDoctor(doctor)) {
                        userDAO.deleteUser(user.getUserId());
                        request.setAttribute("error", "Failed to create doctor record");
                        try {
                            // Reload departments for the form
                            List<Department> departments = departmentDAO.getAllDepartments();
                            request.setAttribute("departments", departments);
                        } catch (SQLException | ClassNotFoundException e) {
                            request.setAttribute("error", "Error loading departments: " + e.getMessage());
                        }
                        request.getRequestDispatcher("/Signup.jsp").forward(request, response);
                        return;
                    }
                }
                response.sendRedirect(request.getContextPath() + "/Login.jsp");
            } else {
                request.setAttribute("error", "Registration failed");
                try {
                    // Reload departments for the form
                    List<Department> departments = departmentDAO.getAllDepartments();
                    request.setAttribute("departments", departments);
                } catch (SQLException | ClassNotFoundException e) {
                    request.setAttribute("error", "Error loading departments: " + e.getMessage());
                }
                request.getRequestDispatcher("/Signup.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "An error occurred during registration: " + e.getMessage());
            try {
                // Reload departments for the form
                List<Department> departments = departmentDAO.getAllDepartments();
                request.setAttribute("departments", departments);
            } catch (SQLException | ClassNotFoundException ex) {
                request.setAttribute("error", "Error loading departments: " + ex.getMessage());
            }
            request.getRequestDispatcher("/Signup.jsp").forward(request, response);
        }
    }

    private void loginUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            User user = userDAO.getUserByEmail(email);
            if (user != null && PasswordUtil.verifyPassword(password, user.getPassword())) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                
                // Redirect based on role
                switch (user.getRole()) {
                    case "admin":
                        response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                        break;
                    case "doctor":
                        response.sendRedirect(request.getContextPath() + "/doctor/dashboard");
                        break;
                    case "patient":
                        response.sendRedirect(request.getContextPath() + "/patient/dashboard");
                        break;
                    default:
                        response.sendRedirect(request.getContextPath() + "/");
                }
            } else {
                request.setAttribute("error", "Invalid email or password");
                request.getRequestDispatcher("/Login.jsp").forward(request, response);
            }
        } catch (Exception e) {
        	 e.printStackTrace();
            request.setAttribute("error", "An error occurred during login");
            request.getRequestDispatcher("/Login.jsp").forward(request, response);
        }
    }

    private void logoutUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/Login.jsp");
    }
    
    
}