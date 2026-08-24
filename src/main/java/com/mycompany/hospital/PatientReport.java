/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital;
import java.util.ArrayList;

/**
 *
 * @author OnkgopotseM
 */
public class PatientReport {
    
    private ArrayList<Patient> patientList;
    
    public PatientReport() {
        patientList = new ArrayList<Patient>();
    }
    
    void addPatient(Patient p) {
        patientList.add(p);
    }
    
    ArrayList<Patient> getPatientList() {
        return patientList;
    }
    
    Patient searchPatient(String id) {
        for(Patient p : patientList) {
            if(p.getPatientID().equals(id)) {
                return p;
            }
        }
        return null;
    }
    void removePatient(Patient p) {
        patientList.remove(p);
    }
}
