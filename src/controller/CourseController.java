package controller;

import dao.CourseDAO;
import java.util.List;
import model.Course;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author WIANDA
 */
public class CourseController {
    private CourseDAO courseDAO = new CourseDAO();
    
    public CourseController(){
    }
    
    public int create(Course course){
        if (course.getCode().trim().isEmpty()
                || course.getCourseName().trim().isEmpty()
                || course.getSKS() <= 0) {
            return -1;
        }
        return courseDAO.create(course);
    }
    
    public List<Course> getAll(){ 
        return courseDAO.getAll();
    }
  
    public int update(Course course, String code){
        if (course.getCourseName().trim().isEmpty()
            || course.getSKS() <= 0) {
            return -1;
        }
        return courseDAO.update(course, code);
    }
    
     public int delete(String code){
        if (code.trim().isEmpty()) {
            return -1;
        }
        return courseDAO.delete(code);
    }
    
    public Course search(String code){
       if (code.trim().isEmpty()) {
           return null;
        }
        return courseDAO.search(code.trim());
    }
    
    public List<Course> getPage(int page) {
        if (page < 1) {
            page = 1;
    }
        int limit = 5;
        int offset = (page - 1) * limit;
     return courseDAO.getPage(limit, offset);
    }
}
