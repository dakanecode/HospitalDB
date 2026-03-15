package dao;
import dao.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Doctor;

import javax.xml.crypto.Data;

public class DoctorDAO {
//    addDoctor(Doctor doctor)
    public void addDoctor(Doctor doctor){
        String sql = "INSERT INTO doctors " +
                "(name, specialty, department, salary, years_experience,is_active )" +
                "VALUES (?, ?, ? , ?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, doctor.getName());
            stmt.setString(2, doctor.getSpecialty());
            stmt.setString(3, doctor.getDepartment());
            stmt.setDouble(4, doctor.getSalary());
            stmt.setInt(5, doctor.getYearsExperience());
            stmt.setBoolean(6, doctor.isActive());
            stmt.executeUpdate();
            System.out.println("✅ Doctor added: " + doctor.getName());

        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
//    getAllDoctors()
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while( rs.next()){
                doctors.add(new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialty"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getInt("years_experience"),
                        rs.getBoolean("is_active")
                ));
            }
        }catch(SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return doctors;
    }
    // findDoctorById(int id)
    public Doctor findDoctorById(int id){
        String sql = "SELECT * FROM doctors WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialty"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getInt("years_experience"),
                        rs.getBoolean("is_active")
                );
            }
        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return null;
    }
    public List<Doctor> getDoctorSpecialty(String specialty){
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE specialty = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, specialty);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                doctors.add(new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialty"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getInt("years_experience"),
                        rs.getBoolean("is_active")
                ));
            }
        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return doctors;
    }
//    updateSalary(int id, double newSalary)
    public void updateSalary(int id, double newSalary){
        String sql = "UPDATE doctors SET salary = ? WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setDouble(1, newSalary);
            stmt.setInt(2,id);
            stmt.executeUpdate();
            System.out.println("Salary updated");
        }catch(SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
//    deleteDoctor(int id)
    public void deleteDoctor(int id){
        String sql = "DELETE FROM doctors WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("✅ doctor deleted!");
        }catch(SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
