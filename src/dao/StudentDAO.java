/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;
import model.Student;

/**
 *
 * @author WIANDA
 */
public class StudentDAO {
   private Connection connection;

   public StudentDAO() {
      try {
         this.connection = DBConnection.getConnection();
      } catch (SQLException ex) {
         Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, (String)null, ex);
      }

   }

   public int create(Student student) {
      try {
         String sql = "INSERT INTO students (NIM, cardID, name, studiProgram) VALUES(?,?,?,?)";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, student.getNim());
         stmt.setString(2, student.getCardID());
         stmt.setString(3, student.getName());
         stmt.setString(4, student.getStudyProgram());
         stmt.executeUpdate();
         return 1;
      } catch (SQLException var4) {
         return 0;
      }
   }

   public List<Student> getAll() {
      List<Student> students = new ArrayList<>();

      try {
         String sql = "SELECT * FROM students";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery();

         while(rs.next()) {
            int id = rs.getInt("studentID");
            String cardID = rs.getString("cardID");
            String NIM = rs.getString("NIM");
            String name = rs.getString("name");
            String studiProgram = rs.getString("studiProgram");
            students.add(new Student(NIM, name, cardID, studiProgram));
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }

      return students;
   }

   public int update(Student student, String nim) {
      try {
         String sql = "UPDATE students SET cardID=?,  name=?, studiProgram=? WHERE NIM=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, student.getCardID());
         stmt.setString(2, student.getName());
         stmt.setString(3, student.getStudyProgram());
         stmt.setString(4, nim);
         stmt.executeUpdate();
         return 1;
      } catch (SQLException var5) {
         return 0;
      }
   }

   public int delete(String nim) {
      try {
         String sql = "DELETE FROM students  WHERE NIM=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, nim);
         stmt.executeUpdate();
         return 1;
      } catch (SQLException var4) {
         return 0;
      }
   }
  
   public Student search(String nim){
    Student student = null;

    try{
        String sql = "SELECT * FROM students WHERE nim=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, nim);

        ResultSet rs = stmt.executeQuery();

        if(rs.next()){
            String cardID = rs.getString("cardID");
            String name = rs.getString("name");
            String studiProgram = rs.getString("studiProgram");

            student = new Student(nim, name, cardID, studiProgram);
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return student;
}
   
   public List<Student> getPage(int limit, int offset){
    List<Student> students = new ArrayList<>();

    try{
        String sql = "SELECT * FROM students LIMIT ? OFFSET ?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, limit);
        stmt.setInt(2, offset);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            String cardID = rs.getString("cardID");
            String nim = rs.getString("nim");
            String name = rs.getString("name");
            String studiProgram = rs.getString("studiProgram"); 

            students.add(new Student(nim, name, cardID, studiProgram));
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return students;
    }
   
}
   
       
