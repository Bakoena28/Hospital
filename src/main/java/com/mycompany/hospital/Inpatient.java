/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital;

/**
 *
 * @author OnkgopotseM
 */
public class Inpatient extends Patient {
    
    private String wardNumber;
    private String bedNumber;
    
    public Inpatient() {
        super();
        this.wardNumber = "";
        this.bedNumber = "";
        this.setCategory("Inpatient");
    }
    
    public String getWardNumber() {
        return wardNumber;
    }
    
    public void setWardNumber(String wardNumber) {
        this.wardNumber = wardNumber;
    }
    
    public String getBedNumber() {
        return bedNumber;
    }
    
    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }
}
