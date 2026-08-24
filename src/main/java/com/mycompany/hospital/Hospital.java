/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospital;

import java.util.Scanner;
/**
 *
 * @author OnkgopotseM
 */
public class Hospital {

static void main(String[] args) {

        Ward ward = new Ward();
        PatientReport report = new PatientReport();
        Scanner s = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("=========== HOSPITAL PATIENT ADMISSION SYSTEM =================");
            System.out.println("1. Register a new patient");
            System.out.println("2. Search for a patient using Patient ID");
            System.out.println("3. Update an existing patient's details");
            System.out.println("4. Delete a patient");
            System.out.println("5. Display all registered patients");
            System.out.println("6. Allocate bed to inpatient");
            System.out.println("7. Release bed");
            System.out.println("8. Display ward layout");
            System.out.println("9. Display available beds");
            System.out.println("10. Display occupied beds");
            System.out.println("11. Display patient beds");
            System.out.println("12. Display ward occupancy percentage");
            System.out.println("0. Exit");
            System.out.println("Enter your choice");
            
           choice = s.nextInt();
           s.nextLine();
           
          switch (choice) {
              case 1:
                  registerPatient(report, ward, s);
                  break;
              case 2:
                  searchPatient(report, s);
                  break;
              case 3:
                  updatePatient(report, s);
                  break;
              case 4:
                  deletePatient(report, ward, s);
                  break;
              case 5:
                  displayAllPatients(report);
                  break;
              case 6:
                  allocateBed(report, ward, s);
                  break;
              case 7:
                  releaseBed(report, ward, s);
                  break;
              case 8:
                  ward.printWardLayout();
                  break;
              case 9:
                  ward.printAvailableBeds();
                  break;
              case 10:
                  ward.printOccupiedBeds();
                  break;
              case 11:
                  displayPatientReport(report);
                  break;
              case 12:
                  ward.printOccupancyPercentage();
                  break;
              case 0:
                  System.out.println("Exiting system. Goodbye!");
                  break;
              default:
                  System.out.println("Invalid choice. Try again.");
          }
        }while (choice != 0);
    }
static void registerPatient(PatientReport report, Ward ward, Scanner s) {
    System.out.println("---- Register New Patient ----");
    System.out.println("Select category: 1-Inpatient 2-Outpatient 3-Emergency");
    int catChoice = s.nextInt();
    s.nextLine();
    
    System.out.print("Enter Patient ID:");
    String patientID = s.nextLine();
    System.out.print("Enter First Name:");
    String firstName = s.nextLine();
    System.out.print("Enter Last Name:");
    String lastName = s.nextLine();
    System.out.print("Enter Age:");
    int age = s.nextInt();
    s.nextLine();
    System.out.print("Enter gender:");
    String gender = s.nextLine();
    System.out.print("Enter Medical Condition:");
    String medicalCondition = s.nextLine();
    
    if(catChoice == 1){
        if (ward.allBedsOccupied()){
            System.out.println("No beds available! Cannot register inpatient.");
            return;
        }
        
        Inpatient i = new Inpatient();
        i.setPatientID(patientID);
        i.setFirstName(firstName);
        i.setLastName(lastName);
        i.setAge(age);
        i.setGender(gender);
        i.setMedicalCondition(medicalCondition);
        i.setCategory("Inpatient");
        
        String bed = ward.allocateBed();
        if(bed != null){
        i.setBedNumber(bed);
        i.setWardNumber("Ward1");
        System.out.println("Bed" + bed + "allocated successfully");
    }
        report.addPatient(i);
        System.out.println("Inpatient registered successfully!");
    } else if (catChoice == 2){
        Patient p = new Patient();
        p.setPatientID(patientID);
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
        p.setGender(gender);
        p.setMedicalCondition(medicalCondition);
        p.setCategory("Outpatient");
        report.addPatient(p);
        System.out.println("Outpatient registered successfully!");
    }else if(catChoice ==3){
     Patient p = new Patient();
     p.setPatientID(patientID);
     p.setFirstName(firstName);
     p.setLastName(lastName);
     p.setAge(age);
     p.setGender(gender);
     p.setMedicalCondition(medicalCondition);
     p.setCategory("Emergency");
     report.addPatient(p);
     System.out.println("Emergency patient registered successfully!");
    }else {
        System.out.println("Invalid category.");
        
    }
    }

static void searchPatient(PatientReport report, Scanner s){
    System.out.println("Enter Patient ID to search:");
    String id =s.nextLine();
    
    Patient found = report.searchPatient(id);
    if (found !=null){
        System.out.println("Pateint Found:");
        System.out.println("Patient ID:" + found.getPatientID());
        System.out.println("Name:" + found.getFirstName()+" "+ found.getLastName());
        System.out.println("Age:" + found.getAge());
        System.out.println("Gender:" + found.getGender());
        System.out.println("Medical Condition:" + found.getMedicalCondition());
        System.out.println("Category:" + found.getCategory());
        
        if(found instanceof Inpatient){
            Inpatient i = (Inpatient)found;
            System.out.println("Ward Number:" + i.getWardNumber());
            System.out.println("Bed Number:" + i.getBedNumber());
        }
    }else {
        System.out.println("Patient with ID" + id + "not found.");
    }
}

static void updatePatient(PatientReport report, Scanner s){
    System.out.print("Enter Patient ID to update: ");
    String id = s.nextLine();
    
    Patient found = report.searchPatient(id);
    if(found !=null){
        System.out.println("Current details:");
        System.out.println("Name:" + found.getFirstName()+ "" + found.getLastName());
        System.out.println("Age:" + found.getAge());
        System.out.println("Gender:" + found.getGender());
        System.out.println("Medical Condition:" + found.getMedicalCondition());
        
        System.out.println("Enter new details:");
        System.out.print("Enter First Name");
        found.setFirstName(s.nextLine());
        System.out.print("Enter Last Name");
        found.setLastName(s.nextLine());
        System.out.print("Enter Age:");
        found.setAge(s.nextInt());
        s.nextLine();
        System.out.print("Enter Gender");
        found.setGender(s.nextLine());
        System.out.print("Enter Medical Condition:");
        found.setMedicalCondition(s.nextLine());
        
        System.out.println("Patient details updated succssfully!");
    }else {
        System.out.println("Patient not found.");
    }
}

static void deletePatient(PatientReport report, Ward ward, Scanner s){
    System.out.print("Enter Patient ID to delete:");
    String id = s.nextLine();
    
    Patient found = report.searchPatient(id);
    if(found != null){
        if(found instanceof Inpatient){
            Inpatient i = (Inpatient) found;
            ward.releaseBed(i.getBedNumber());
            System.out.println("Bed" + i.getBedNumber() + "released.");
        }
        report.removePatient(found);
        System.out.println("Patient deleted successfully!");
    }else{
        System.out.println("Patient not found.");
    }
}

static void displayAllPatients(PatientReport report){
    if(report.getPatientList().isEmpty()){
        System.out.println("No patients registered.");
        return;
    }
    System.out.println("----All Registered Patients----");
    for(int i = 0; i < report.getPatientList().size();i++){
    Patient p = report.getPatientList().get(i);
    System.out.println("Patient" + (i + 1)+ ":");
    System.out.println("Patient ID:" + p.getPatientID());
    System.out.println("Name:" + p.getFirstName()+ "" + p.getLastName());
    System.out.println("Category:"+ p.getCategory());
    System.out.println("--------------");
}
    System.out.println("Total patients:" + report.getPatientList().size());
}
static void allocateBed(PatientReport report, Ward ward, Scanner s){
    System.out.print("Enter Patient ID:");
    String id = s.nextLine();
    
    Patient found = report.searchPatient(id);
    if(found != null&&found instanceof Inpatient){
        Inpatient i = (Inpatient) found;
        if (ward.allBedsOccupied()){
            System.out.println("No beds available");
            return;
        }
        String bed = ward.allocateBed();
        if (bed !=null){
        i.setBedNumber(bed);
        System.out.println("Bed" + bed + "allocated to" + i.getFirstName());
        
    }
    }else {
        System.out.println("Inpatient not found");
    }
}
static void releaseBed(PatientReport report, Ward ward, Scanner s){
    System.out.print("Enter Patient ID to release bed:");
    String id = s.nextLine();
    
    Patient found = report.searchPatient(id);
    if (found !=null && found instanceof Inpatient){
        Inpatient i = (Inpatient) found;
        boolean released = ward.releaseBed(i.getBedNumber());
        if (released){
            System.out.println("Bed" + i.getBedNumber()+ "release for" + i.getFirstName());
            i.setBedNumber("");
        }else {
            System.out.println("Bed was not occupied.");
        }
        }else {
                System.out.println("Inpatient not found.");
                }
    }

static void displayPatientReport(PatientReport report){
    System.out.println("==========PATIENT REPORT============");
    System.out.println("Total registered patients:" + report.getPatientList().size());
    
    int inpatientCount = 0;
    int outpatientCount = 0;
    int emergencyCount = 0;
    
    for(Patient p : report.getPatientList()){
        if(p.getCategory().equals("Inpatient")){
            inpatientCount++;
        }else if(p.getCategory().equals("Outpatient")){
            outpatientCount++;
        }else if(p.getCategory().equals("Emergency")){
            emergencyCount++;
        }
    }
    System.out.println("Inpatients:" + inpatientCount);
    System.out.println("Outpatients:" + outpatientCount);
    System.out.println("Emergency:" + emergencyCount);
    System.out.println("================================================");
}

}
    



