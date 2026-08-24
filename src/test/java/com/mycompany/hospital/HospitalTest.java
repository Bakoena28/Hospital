/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

package com.mycompany.hospital;

import org.junit.Test;
import static org.junit.Assert.*;

public class HospitalTest {
    
    @Test
    public void testPatientCreation() {
        Patient p = new Patient();
        p.setPatientID("P001");
        p.setFirstName("John");
        p.setLastName("Doe");
        p.setAge(30);
        
        assertEquals("P001", p.getPatientID());
        assertEquals("John", p.getFirstName());
        assertEquals(30, p.getAge());
    }
    
    @Test
    public void testInpatient() {
        Inpatient i = new Inpatient();
        i.setBedNumber("B01");
        i.setWardNumber("Ward1");
        
        assertEquals("B01", i.getBedNumber());
        assertTrue(i instanceof Patient);
    }
    
    @Test
    public void testWard() {
        Ward ward = new Ward();
        assertFalse(ward.allBedsOccupied());
        assertEquals(0, ward.getOccupiedCount());
    }
    
    @Test
    public void testBedAllocation() {
        Ward ward = new Ward();
        String bed = ward.allocateBed();
        assertNotNull(bed);
        assertEquals(1, ward.getOccupiedCount());
    }
    
    @Test
    public void testPatientReport() {
        PatientReport report = new PatientReport();
        Patient p = new Patient();
        report.addPatient(p);
        assertEquals(1, report.getPatientList().size());
    }
}