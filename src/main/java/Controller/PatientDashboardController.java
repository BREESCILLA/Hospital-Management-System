package Controller;

import DAO.AppointmentDAO;

import DAO.MedicalRecordDAO;
import DAO.PatientDAO;
import Model.Appointment;
import Model.MedicalRecord;
import Model.Patient;
import Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/patient/dashboard")
public class PatientDashboardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private AppointmentDAO appointmentDAO;
    private MedicalRecordDAO medicalRecordDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        appointmentDAO = new AppointmentDAO();
        medicalRecordDAO = new MedicalRecordDAO();
        patientDAO = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !user.getRole().equals("patient")) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {
            // Get patient information
            Patient patient = patientDAO.getPatientByUserId(user.getUserId());
           
            if (patient == null) {
              //  response.sendError(HttpServletResponse.SC_NOT_FOUND, "Patient record not found");
            	  request.setAttribute("error", "Patient profile not found. Please contact administrator.");
                  request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }

            // Get upcoming appointments
           List<Appointment> appointments = appointmentDAO.getAppointmentsByPatient(patient.getPatientId());
            
            // Get recent medical records
           List<MedicalRecord> medicalRecords = medicalRecordDAO.getMedicalRecordsByPatient(patient.getPatientId());
            
           // if (medicalRecords.isEmpty()) {
          //      System.out.println("No medical records found for patient ID: " + patient.getPatientId());
          //  }
            
            // Set attributes for the JSP
            request.setAttribute("patient", patient);
            request.setAttribute("appointments", appointments);
           request.setAttribute("medicalRecords", medicalRecords);

            // Forward to the dashboard JSP
            request.getRequestDispatcher("/patient/dashboard.jsp").forward(request, response);
        } catch (Exception e) {
        	e.printStackTrace();
            request.setAttribute("error", "An error occurred while loading the dashboard");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}