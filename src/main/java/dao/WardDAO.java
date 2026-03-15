package dao;

import dao.DatabaseConnection;
import model.Ward;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WardDAO {

//    addWard(Ward w)
    public void addWard(Ward w){
        String sql = "INSERT INTO ward " +
                "(ward_name, ward_type, capacity, current_occupany, department, is_active)" +
                "VALUES(?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){

            stmts.setString(1, w.getWardName());
            stmts.setString(2,w.getWardType());
            stmts.setInt(3, w.getCapacity());
            stmts.setInt(4, w.getCurrentOccupany());
            stmts.setString(5, w.getDepartment());
            stmts.setBoolean(6, w.isActive());

            stmts.executeUpdate();
            System.out.println("✅ Ward added: " + w.getWardName());
        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    //    getAllWards()
    public List<Ward> getAllWards(){
        List<Ward> wards = new ArrayList<>();
        String sql = "SELECT * FROM ward";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql);
            ResultSet rs = stmts.executeQuery()){
            while (rs.next()){
                wards.add(new Ward(
                        rs.getInt("id"),
                        rs.getString("ward_name"),
                        rs.getString("ward_type"),
                        rs.getInt("capacity"),
                        rs.getInt("current_occupany"),
                        rs.getString("department"),
                        rs.getBoolean("is_active")
                ));
            }

        } catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return wards;
    }

//    findWardById(int id)
    public Ward findWardById(int id){
        String sql = "SELECT * FROM ward WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1, id);
            ResultSet rs = stmts.executeQuery();
            if(rs.next()){
                return new Ward(
                        rs.getInt("id"),
                        rs.getString("ward_name"),
                        rs.getString("ward_type"),
                        rs.getInt("capacity"),
                        rs.getInt("current_occupany"),
                        rs.getString("department"),
                        rs.getBoolean("is_active")
                );
            }

        }catch (SQLException e){
            System.out.println("❌ Error: " + e.getMessage());
        }
        return null;
    }

//    getWardsByDepartment(String department)
    public List<Ward> getWardsByDepartment(String department){
        List<Ward> wards = new ArrayList<>();
        String sql = "SELECT * FROM ward WHERE department = ?";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setString(1, department);
            ResultSet rs = stmts.executeQuery();

            while(rs.next()){
                wards.add(new Ward(
                        rs.getInt("id"),
                        rs.getString("ward_name"),
                        rs.getString("ward_type"),
                        rs.getInt("capacity"),
                        rs.getInt("current_occupany"),
                        rs.getString("department"),
                        rs.getBoolean("is_active")
                ));
            }

        } catch (SQLException e){
            System.out.println("❌ Error:" + e.getMessage());
        }
        return wards;
    }


//    updateOccupancy(int id, int newOccupancy)
    public void updateOccupancy(int id, int newOccupancy){
        String sql = "UPDATE ward SET current_occupany = ? WHERE id =?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1, newOccupancy);
            stmts.setInt(2,id);
            stmts.executeUpdate();
            System.out.println("✅ Occupancy updated!");
        } catch (SQLException e){
            System.out.println("❌ Error:" + e.getMessage());
        }
    }

//    getAvailableWards()          ← where occupancy < capacity
    public List<Ward> getAvailableWards(){
        List<Ward> wards = new ArrayList<>();
        String sql = "SELECT * FROM ward WHERE current_occupany < capacity";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql);
            ResultSet rs = stmts.executeQuery()){

            while (rs.next()){
                wards.add(new Ward(
                        rs.getInt("id"),
                        rs.getString("ward_name"),
                        rs.getString("ward_type"),
                        rs.getInt("capacity"),
                        rs.getInt("current_occupany"),
                        rs.getString("department"),
                        rs.getBoolean("is_active")
                ));
            }

        } catch (SQLException e){
            System.out.println("❌ Error:" + e.getMessage());
        }
        return wards;
    }
//    deleteWard(int id)

    public void deleteWard(int id){
        String sql = "DELETE FROM ward WHERE id = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmts = conn.prepareStatement(sql)){
            stmts.setInt(1, id);
            stmts.executeUpdate();

            System.out.println("Ward deleted");

        } catch (SQLException e){
            System.out.println("❌ Error" + e.getMessage());
        }
    }
}
