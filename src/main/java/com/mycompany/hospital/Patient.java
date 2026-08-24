/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital;

/**
 *
 * @author OnkgopotseM
 */
public class Patient {
   
       
    private String patientID;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private String category;
    
    public Patient() {
        this.patientID = "";
        this.firstName = "";
        this.lastName = "";
        this.age = 0;
        this.gender = "";
        this.medicalCondition = "";
        this.category = "";
        
    }
    
    public String getPatientID() {
        return patientID;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getGender() {
        return gender;
    }
    
    public String getMedicalCondition() {
        return medicalCondition;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
        
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public void setAge(int Age) {
        this.age = Age;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    

    }


    

