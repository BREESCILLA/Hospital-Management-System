package DAO;

import Model.Patient;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:8889/hospital_management";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public boolean addPatient(Patient patient) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO patients (user_id, date_of_birth, gender, blood_group, address, medical_history) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patient.getUserId());
            pstmt.setDate(2, patient.getDateOfBirth());
            pstmt.setString(3, patient.getGender());
            pstmt.setString(4, patient.getBloodGroup());
            pstmt.setString(5, patient.getAddress());
            pstmt.setString(6, patient.getMedicalHistory());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public Patient getPatientById(int patientId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT p.*, u.name, u.email, u.phone " +
                    "FROM patients p " +
                    "JOIN users u ON p.user_id = u.user_id " +
                    "WHERE p.patient_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patientId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Patient patient = new Patient();
                    patient.setPatientId(rs.getInt("patient_id"));
                    patient.setUserId(rs.getInt("user_id"));
                    patient.setDateOfBirth(rs.getDate("date_of_birth"));
                    patient.setGender(rs.getString("gender"));
                    patient.setBloodGroup(rs.getString("blood_group"));
                    patient.setAddress(rs.getString("address"));
                    patient.setMedicalHistory(rs.getString("medical_history"));
                    return patient;
                }
            }
        }
        return null;
    }

    public boolean updatePatient(Patient patient) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE patients SET date_of_birth = ?, gender = ?, blood_group = ?, " +
                    "address = ?, medical_history = ? WHERE patient_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, patient.getDateOfBirth());
            pstmt.setString(2, patient.getGender());
            pstmt.setString(3, patient.getBloodGroup());
            pstmt.setString(4, patient.getAddress());
            pstmt.setString(5, patient.getMedicalHistory());
            pstmt.setInt(6, patient.getPatientId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }

    public boolean deletePatient(int patientId) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM patients WHERE patient_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patientId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        }
    }

    public List<Patient> getAllPatients() throws SQLException, ClassNotFoundException {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT p.*, u.name, u.email, u.phone " +
                    "FROM patients p " +
                    "JOIN users u ON p.user_id = u.user_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Patient patient = new Patient();
                patient.setPatientId(rs.getInt("patient_id"));
                patient.setUserId(rs.getInt("user_id"));
                patient.setDateOfBirth(rs.getDate("date_of_birth"));
                patient.setGender(rs.getString("gender"));
                patient.setBloodGroup(rs.getString("blood_group"));
                patient.setAddress(rs.getString("address"));
                patient.setMedicalHistory(rs.getString("medical_history"));
                patients.add(patient);
            }
        }
        return patients;
    }

    public Patient getPatientByUserId(int userId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT p.*, u.name, u.email, u.phone " +
                    "FROM patients p " +
                    "JOIN users u ON p.user_id = u.user_id " +
                    "WHERE p.user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Patient patient = new Patient();
                    patient.setPatientId(rs.getInt("patient_id"));
                    patient.setUserId(rs.getInt("user_id"));
                    patient.setDateOfBirth(rs.getDate("date_of_birth"));
                    patient.setGender(rs.getString("gender"));
                    patient.setBloodGroup(rs.getString("blood_group"));
                    patient.setAddress(rs.getString("address"));
                    patient.setMedicalHistory(rs.getString("medical_history"));
                    return patient;
                }
            }
        }
        return null;
    }
    
    
    public List<Patient> getPatientsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT DISTINCT p.* FROM patients p " +
                     "JOIN appointments a ON p.patient_id = a.patient_id " +
                     "WHERE a.doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Patient patient = new Patient();
                    patient.setPatientId(rs.getInt("patient_id"));
                    patient.setUserId(rs.getInt("user_id"));
                    patient.setDateOfBirth(rs.getDate("date_of_birth"));
                    patient.setGender(rs.getString("gender"));
                    patient.setBloodGroup(rs.getString("blood_group"));
                    patient.setAddress(rs.getString("address"));
                    patient.setMedicalHistory(rs.getString("medical_history"));
                    patients.add(patient);
                }
            }
        }
        return patients;
    }
    
    
    
    
    
    
}