/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Lecturer;

/**
 *
 * @author WIANDA
 */
public class LecturerDAO {
    private Connection connection;
    public LecturerDAO(){
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
     public int create(Lecturer lecturer) {
      try {
         String sql = "INSERT INTO lecturers (idCard, name, nidn, expertise) VALUES(?,?,?,?)";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, lecturer.getIdCard());
         stmt.setString(2, lecturer.getName());
         stmt.setString(3, lecturer.getNidn());
         stmt.setString(4, lecturer.getExpertise());
         stmt.executeUpdate();
         return 1;
      } catch (SQLException var4) {
         return 0;
      }
   }
     
     public List<Lecturer> getAll(){
        List<Lecturer> lecturers = new ArrayList<>();
        
        try {
            String sql = "SELECT * FROM lecturers";
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                String idCard = rs.getString("idCard");
                String name = rs.getString("name");
                String nidn = rs.getString("nidn");
                String expertise = rs.getString("expertise");
                
                lecturers.add(new Lecturer(idCard, name, nidn, expertise));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return lecturers;
    }

    public int update(Lecturer lecturer, String nidn) {
      try {
         String sql = "UPDATE lecturers SET idCard=?,  name=?, expertise=? WHERE nidn=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, lecturer.getIdCard());
         stmt.setString(2, lecturer.getName());
         stmt.setString(3, lecturer.getExpertise());
         stmt.setString(4, nidn);
         stmt.executeUpdate();
         return 1;
      } catch (SQLException var5) {
         return 0;
      }
   }
    
    public int delete(String nidn) {
      try {
         String sql = "DELETE FROM lecturers  WHERE nidn=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, nidn);
         stmt.executeUpdate();
         return 1;
      } catch (SQLException var4) {
         return 0;
      }
   }
   
   public Lecturer search(String nidn){
    Lecturer lecturer = null;

    try{
        String sql = "SELECT * FROM lecturers WHERE nidn=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, nidn);

        ResultSet rs = stmt.executeQuery();

        if(rs.next()){
            String idCard = rs.getString("idCard");
            String name = rs.getString("name");
            String expertise = rs.getString("expertise");

            lecturer = new Lecturer(idCard, name, nidn, expertise);
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return lecturer;
   }
   
   public List<Lecturer> getPage(int limit, int offset){
    List<Lecturer> lecturers = new ArrayList<>();

    try{
        String sql = "SELECT * FROM lecturers LIMIT ? OFFSET ?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, limit);
        stmt.setInt(2, offset);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            String idCard = rs.getString("idCard");
            String name = rs.getString("name");
            String nidn = rs.getString("nidn");
            String expertise = rs.getString("expertise");

            lecturers.add(new Lecturer(idCard, name, nidn, expertise));
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return lecturers;
    }
}
