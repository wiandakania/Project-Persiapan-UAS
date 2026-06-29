/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.LecturerDAO;
import java.util.List;
import model.Lecturer;

/**
 *
 * @author WIANDA
 */
public class LecturerController {
    private LecturerDAO lecturerDAO = new LecturerDAO();
    
    public LecturerController(){
    }
    
    public int create(Lecturer lecturer){
        if(lecturer.getNidn().trim().isEmpty()
        || lecturer.getName().trim().isEmpty()
        || lecturer.getIdCard().trim().isEmpty()
        || lecturer.getExpertise().trim().isEmpty()){
        return -1;
      }

    if(lecturer.getNidn().trim().length() != 5){
        return -2;
      }
        return lecturerDAO.create(lecturer);
    }
    
    public List<Lecturer> getAll(){
        return lecturerDAO.getAll();
    }  
    
    public int update(Lecturer lecturer, String nidn){
        if(lecturer.getName().trim().isEmpty()
        || lecturer.getIdCard().trim().isEmpty()
        || lecturer.getExpertise().trim().isEmpty()){
        return -1;
      }
        return lecturerDAO.update(lecturer, nidn);
    }
    
     public int delete(String nidn){
        if(nidn.trim().isEmpty()){
        return -1;
      }
        return lecturerDAO.delete(nidn);
    }
    
    public Lecturer search(String nidn){
       if(nidn.trim().isEmpty()){
        return null;
      }
        return lecturerDAO.search(nidn.trim());
    }
    
    public List<Lecturer> getPage(int page){
        if(page < 1){
           page = 1;
       }
        int limit = 5;
        int offset = (page - 1) * limit;
    return lecturerDAO.getPage(limit, offset);
    }  
}
