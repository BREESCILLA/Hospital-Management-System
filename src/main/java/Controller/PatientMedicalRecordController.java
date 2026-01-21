package Controller;

import DAO.MedicalRecordDAO;
import DAO.PatientDAO;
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

@WebServlet("/patient/medical-record")
public class PatientMedicalRecordController extends HttpServlet {
    private MedicalRecordDAO medicalRecordDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        medicalRecordDAO = new MedicalRecordDAO();
        patientDAO = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !"patient".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {
            Patient patient = patientDAO.getPatientByUserId(user.getUserId());
            if (patient == null) {
                request.setAttribute("error", "Patient profile not found.");
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }
            List<MedicalRecord> medicalRecords = medicalRecordDAO.getMedicalRecordsByPatient(patient.getPatientId());
            request.setAttribute("medicalRecords", medicalRecords);
            request.getRequestDispatcher("/patient/medical-record.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while loading medical records.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
