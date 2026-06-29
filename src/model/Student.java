/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Person;
import model.KRS;
import java.util.ArrayList;
/**
 *
 * @author WIANDA
 */
public class Student extends Person {
    private String nim;
    private String studyProgram;
    private ArrayList<KRS> krsList;
    
    public Student(String nim, String name, 
                   String idCard, String studyProgram){
        
        super(idCard, name);
       
        this.nim = nim;
        this.studyProgram = studyProgram;
        krsList = new ArrayList<>();
    }
    
    @Override
    public String toString(){
        return this.name;
    }
    public String getNim(){
        return nim;
    }
    public String getCardID() {
      return this.idCard;
   }
    public String getName(){
        return name;
    }
    public String getStudyProgram(){
        return studyProgram;
    }
    public void addKRS(KRS krs){
        krsList.add(krs);
    }
}
