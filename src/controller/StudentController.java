/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import java.util.List;
import model.Student;

/**
 *
 * @author WIANDA
 */
public class StudentController {
   private StudentDAO studentDAO = new StudentDAO();

   public StudentController() {
   }

   public int create(Student student) {
      if (student.getNim().trim().isEmpty()
                || student.getName().trim().isEmpty()
                || student.getCardID().trim().isEmpty()
                || student.getStudyProgram().trim().isEmpty()) {
            return -1;
        }

        if (student.getNim().trim().length() != 10) {
            return -2;
        }

        return studentDAO.create(student);
   }

   public List<Student> getAll() {
      return this.studentDAO.getAll();
   }

   public int update(Student student, String nim) {
       if (student.getName().trim().isEmpty()
          || student.getCardID().trim().isEmpty()
          || student.getStudyProgram().trim().isEmpty()) {
          return -1;
        }
        return studentDAO.update(student, nim);
   }

   public int delete(String nim) {
       if (nim.trim().isEmpty()) {
            return -1;
        }
        return studentDAO.delete(nim);
   }
   
   public Student search(String nim){
        if (nim.trim().isEmpty()) {
            return null;
        }
        return studentDAO.search(nim.trim());
   }
   
   public List<Student> getPage(int page){
    if (page < 1) {
        page = 1;
    } 
    int limit = 5;
    int offset = (page - 1) * limit;
    return studentDAO.getPage(limit, offset);
   }
}
