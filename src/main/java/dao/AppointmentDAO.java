package dao;

import dao.DatabaseConnection;
import model.Appointment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    public void addAppointment(Appointment a){
        String sql = "INSERT INTO appointments " +
                "(patient_id, doctor_id,date_time,status, reason)"+
                "VALUES(?, ?, ?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stms = conn.prepareStatement(sql)){

            stms.setInt(1, a.getPatientId());
            stms.setInt(2, a.getDoctorId());
            stms.setString(3, a.getDateTime());
            stms.setString(4, a.getStatus());
            stms.setString(5, a.getReason());

            stms.executeUpdate();
            System.out.println("✅ Appointment added: " + a.getPatientId());

        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public List<Appointment> getAllAppointments(){
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql);
            ResultSet rs = stmts.executeQuery()){
            while (rs.next()){
                appointments.add(new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("date_time"),
                        rs.getString("status"),
                        rs.getString("reason")
                ));
            }

        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return appointments;
    }

    // findAppointmentById
    public Appointment findAppointmentById(int id){
        String sql = "SELECT * FROM appointments WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1, id);
            ResultSet rs = stmts.executeQuery();
            if(rs.next()){
                return new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("date_time"),
                        rs.getString("status"),
                        rs.getString("reason")
                );
            }

        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return null;
    }
public List<Appointment> getAppointmentsByDoctor(int doctorId){
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE doctor_id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1,doctorId);
            ResultSet rs = stmts.executeQuery();
            while (rs.next()){
                appointments.add(new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("date_time"),
                        rs.getString("status"),
                        rs.getString("reason")
                ));
            }

        }catch (SQLException e){
            System.out.println("❌ Error:" + e.getMessage());
        }

        return appointments;
}

public List<Appointment>getAppointmentsByPatient(int patientId){
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE patient_id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){

            stmts.setInt(1, patientId);
            ResultSet rs = stmts.executeQuery();
            while (rs.next()){
                appointments.add(new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("date_time"),
                        rs.getString("status"),
                        rs.getString("reason")

                ));
            }

        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return appointments;
}

public void updateStatus(int id, String newStatus){
        String sql = "UPDATE appointments SET status = ? WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setString(1, newStatus);
            stmts.setInt(2, id);
            stmts.executeUpdate();

            System.out.println("✅ Status updated!");

        } catch (SQLException e){
            System.out.println("❌ Error:" + e.getMessage());
        }
}

    public void deleteAppointment(int id){
        String sql = "DELETE FROM appointments WHERE id = ? ";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1, id);
            stmts.executeUpdate();

            System.out.println("Appointment Deleted!");


        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }




}




