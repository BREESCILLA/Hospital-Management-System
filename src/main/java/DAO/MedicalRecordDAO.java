package DAO;

import Model.MedicalRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordDAO {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:8889/hospital_management";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public boolean addMedicalRecord(MedicalRecord medicalRecord) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO medical_records (patient_id, doctor_id, appointment_id, diagnosis, prescription, notes) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, medicalRecord.getPatientId());
            pstmt.setInt(2, medicalRecord.getDoctorId());
            pstmt.setInt(3, medicalRecord.getAppointmentId());
            pstmt.setString(4, medicalRecord.getDiagnosis());
            pstmt.setString(5, medicalRecord.getPrescription());
            pstmt.setString(6, medicalRecord.getNotes());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public MedicalRecord getMedicalRecordById(int recordId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT mr.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM medical_records mr " +
                    "JOIN patients p ON mr.patient_id = p.patient_id " +
                    "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE mr.record_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, recordId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    MedicalRecord medicalRecord = new MedicalRecord();
                    medicalRecord.setRecordId(rs.getInt("record_id"));
                    medicalRecord.setPatientId(rs.getInt("patient_id"));
                    medicalRecord.setDoctorId(rs.getInt("doctor_id"));
                    medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
                    medicalRecord.setDiagnosis(rs.getString("diagnosis"));
                    medicalRecord.setPrescription(rs.getString("prescription"));
                    medicalRecord.setNotes(rs.getString("notes"));
                    medicalRecord.setCreatedAt(rs.getString("created_at"));
                    medicalRecord.setDoctorName(rs.getString("doctor_name"));
                    return medicalRecord;
                }
            }
        }
        return null;
    }

    public boolean updateMedicalRecord(MedicalRecord medicalRecord) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE medical_records SET diagnosis = ?, prescription = ?, notes = ? WHERE record_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, medicalRecord.getDiagnosis());
            pstmt.setString(2, medicalRecord.getPrescription());
            pstmt.setString(3, medicalRecord.getNotes());
            pstmt.setInt(4, medicalRecord.getRecordId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }

    public boolean deleteMedicalRecord(int recordId) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM medical_records WHERE record_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, recordId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        }
    }

    public List<MedicalRecord> getAllMedicalRecords() throws SQLException, ClassNotFoundException {
        List<MedicalRecord> medicalRecords = new ArrayList<>();
        String sql = "SELECT mr.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM medical_records mr " +
                    "JOIN patients p ON mr.patient_id = p.patient_id " +
                    "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                MedicalRecord medicalRecord = new MedicalRecord();
                medicalRecord.setRecordId(rs.getInt("record_id"));
                medicalRecord.setPatientId(rs.getInt("patient_id"));
                medicalRecord.setDoctorId(rs.getInt("doctor_id"));
                medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
                medicalRecord.setDiagnosis(rs.getString("diagnosis"));
                medicalRecord.setPrescription(rs.getString("prescription"));
                medicalRecord.setNotes(rs.getString("notes"));
                medicalRecord.setCreatedAt(rs.getString("created_at"));
                medicalRecord.setDoctorName(rs.getString("doctor_name"));
                medicalRecords.add(medicalRecord);
            }
        }
        return medicalRecords;
    }

    public List<MedicalRecord> getMedicalRecordsByPatient(int patientId) throws SQLException, ClassNotFoundException {
        List<MedicalRecord> medicalRecords = new ArrayList<>();
        String sql = "SELECT mr.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM medical_records mr " +
                    "JOIN patients p ON mr.patient_id = p.patient_id " +
                    "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE mr.patient_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patientId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    MedicalRecord medicalRecord = new MedicalRecord();
                    medicalRecord.setRecordId(rs.getInt("record_id"));
                    medicalRecord.setPatientId(rs.getInt("patient_id"));
                    medicalRecord.setDoctorId(rs.getInt("doctor_id"));
                    medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
                    medicalRecord.setDiagnosis(rs.getString("diagnosis"));
                    medicalRecord.setPrescription(rs.getString("prescription"));
                    medicalRecord.setNotes(rs.getString("notes"));
                    medicalRecord.setCreatedAt(rs.getString("created_at"));
                    medicalRecord.setDoctorName(rs.getString("doctor_name"));
                    medicalRecords.add(medicalRecord);
                }
            }
        }
        return medicalRecords;
    }

    public List<MedicalRecord> getMedicalRecordsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        List<MedicalRecord> medicalRecords = new ArrayList<>();
        String sql = "SELECT mr.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM medical_records mr " +
                    "JOIN patients p ON mr.patient_id = p.patient_id " +
                    "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE mr.doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    MedicalRecord medicalRecord = new MedicalRecord();
                    medicalRecord.setRecordId(rs.getInt("record_id"));
                    medicalRecord.setPatientId(rs.getInt("patient_id"));
                    medicalRecord.setDoctorId(rs.getInt("doctor_id"));
                    medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
                    medicalRecord.setDiagnosis(rs.getString("diagnosis"));
                    medicalRecord.setPrescription(rs.getString("prescription"));
                    medicalRecord.setNotes(rs.getString("notes"));
                    medicalRecord.setCreatedAt(rs.getString("created_at"));
                    medicalRecord.setDoctorName(rs.getString("doctor_name"));
                    medicalRecords.add(medicalRecord);
                }
            }
        }
        return medicalRecords;
    }

    public MedicalRecord getMedicalRecordByAppointment(int appointmentId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT mr.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM medical_records mr " +
                    "JOIN patients p ON mr.patient_id = p.patient_id " +
                    "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE mr.appointment_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    MedicalRecord medicalRecord = new MedicalRecord();
                    medicalRecord.setRecordId(rs.getInt("record_id"));
                    medicalRecord.setPatientId(rs.getInt("patient_id"));
                    medicalRecord.setDoctorId(rs.getInt("doctor_id"));
                    medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
                    medicalRecord.setDiagnosis(rs.getString("diagnosis"));
                    medicalRecord.setPrescription(rs.getString("prescription"));
                    medicalRecord.setNotes(rs.getString("notes"));
                    medicalRecord.setCreatedAt(rs.getString("created_at"));
                    medicalRecord.setDoctorName(rs.getString("doctor_name"));
                    return medicalRecord;
                }
            }
        }
        return null;
    }
}