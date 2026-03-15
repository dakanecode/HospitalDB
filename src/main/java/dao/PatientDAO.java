package dao;
import model.Patient;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    // ADD patient to database
    public void addPatient(Patient patient) {
        String sql = "INSERT INTO patients " +
                "(name, age, diagnosis, admitted) " +
                "VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1,  patient.getName());
            stmt.setInt(2,     patient.getAge());
            stmt.setString(3,  patient.getDiagnosis());
            stmt.setBoolean(4, patient.isAdmitted());
            stmt.executeUpdate();
            System.out.println("✅ Patient added: " + patient.getName());
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    // GET all patients
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                patients.add(new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("diagnosis"),
                        rs.getBoolean("admitted")
                ));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        return patients;
    }
    // FIND patient by id
    public Patient findPatientById(int id) {
        String sql = "SELECT * FROM patients WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("diagnosis"),
                        rs.getBoolean("admitted")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        return null;
    }

    // UPDATE diagnosis
    public void updateDiagnosis(int id, String newDiagnosis) {
        String sql = "UPDATE patients SET diagnosis = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newDiagnosis);
            stmt.setInt(2, id);
            stmt.executeUpdate();

            System.out.println("✅ Diagnosis updated!");

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // DELETE patient
    public void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("✅ Patient deleted!");

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // GET admitted patients only
    public List<Patient> getAdmittedPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE admitted = TRUE";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                patients.add(new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("diagnosis"),
                        rs.getBoolean("admitted")
                ));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        return patients;
    }
}
