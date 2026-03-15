package dao;
import model.Nurse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NurseDAO {
//     addNurse(Nurse nurse)
    public void addNurse(Nurse nurse){
        String sql = "INSERT INTO nurses " +
                "(name, assigned_ward, department, shift, salary, years_experience, is_active ) " +
                "VALUES(?,?,?,?,?,?,?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1,nurse.getName());
                stmt.setString(2,nurse.getAssigned_ward());
                stmt.setString(3,nurse.getDepartment());
                stmt.setString(4,nurse.getShift());
                stmt.setDouble(5,nurse.getSalary());
                stmt.setInt(6,nurse.getYearsExperience());
                stmt.setBoolean(7,nurse.isActive());
                stmt.executeUpdate();
                System.out.println("✅ Nurse added: " + nurse.getName());
        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    // get All Nurses
    // return a list of nurses
    public List<Nurse> getAllNurses(){
        List<Nurse> nurses = new ArrayList<>();
        String sql = "SELECT * FROM nurses";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql);
            ResultSet rs = stmts.executeQuery()){
                while (rs.next()){
                    nurses.add(new Nurse(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("assigned_ward"),
                            rs.getString("department"),
                            rs.getString("shift"),
                            rs.getDouble("salary"),
                            rs.getInt("years_experience"),
                            rs.getBoolean("is_active")
                    ));
                }
        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return  nurses;
    }

    public Nurse findNurseById(int id){
        String sql = "SELECT * FROM nurses WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)) {
            stmts.setInt(1, id);
            ResultSet rs = stmts.executeQuery();
            if(rs.next()){
                return new Nurse(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("assigned_ward"),
                        rs.getString("department"),
                        rs.getString("shift"),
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

    // getNurses by shift
    public List<Nurse> getNursesByShift(String shift){
        List<Nurse> nurses = new ArrayList<>();
        String sql = "SELECT * FROM nurses WHERE shift = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stms = conn.prepareStatement(sql))
            {   stms.setString(1, shift);
                ResultSet rs = stms.executeQuery();

            while (rs.next()){
                nurses.add(new Nurse(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("assigned_ward"),
                        rs.getString("department"),
                        rs.getString("shift"),
                        rs.getDouble("salary"),
                        rs.getInt("years_experience"),
                        rs.getBoolean("is_active")
                ));
            }

        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return nurses;
    }
    public List<Nurse> getNursesByWard(String ward){
        List<Nurse> nurses = new ArrayList<>();
        String sql = "SELECT * FROM nurses WHERE assigned_ward = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql))

            {   stmts.setString(1,ward);
                ResultSet rs = stmts.executeQuery();

            while(rs.next()){
                nurses.add(new Nurse(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("assigned_ward"),
                        rs.getString("department"),
                        rs.getString("shift"),
                        rs.getDouble("salary"),
                        rs.getInt("years_experience"),
                        rs.getBoolean("is_active")
                ));
            }

        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return nurses;
    }

    public void updateSalary(int id, double newSalary){
        String sql = "UPDATE nurses SET salary = ? WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setDouble(1, newSalary);
            stmts.setInt(2,id);
            stmts.executeUpdate();

            System.out.println("✅ Salary updated!");
        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public void deleteNurse(int id){
        String sql = "DELETE FROM nurses WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1, id);
            stmts.executeUpdate();

            System.out.println("Nurse Deleted!");

        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }







}


