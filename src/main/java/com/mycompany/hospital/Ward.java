/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital;

/**
 *
 * @author OnkgopotseM
 */
public class Ward {
    
    private String[][] bedLayout;
    private boolean[][] bedOccupied;
    private int totalBeds;
    
    public Ward() {
        totalBeds = 20;
        bedLayout = new String[4][5];
        bedOccupied = new boolean[4][5];
        initializeBeds();
    }
    
    private void initializeBeds() {
        int bedNum = 1;
        for(int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                if(bedNum < 10) {
                    bedLayout[row][col] = "BO" + bedNum;
                } else {
                    bedLayout[row][col] = "B" + bedNum;
                }
                bedOccupied[row][col] = false;
                bedNum++;
            }
        }
    }
    
    String allocateBed() {
        for(int row = 0; row < 4; row++) {
            for(int col = 0; col < 5; col++){
                if (!bedOccupied[row][col]) {
                    bedOccupied[row][col] = true;
                    return bedLayout[row][col];
                }
            }
        }
        return null;
    }
    
    boolean releaseBed(String bedNumber) {
        for(int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                if(bedLayout[row][col].equals(bedNumber)) {
                    if(bedOccupied[row][col]) {
                        bedOccupied[row][col] = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }
    void printWardLayout()  {
        System.out.println("====== WARD LAYOUT (4*5) ======");
        for(int row = 0; row < 4;row++) {
            for(int col = 0; col < 5; col++) {
                String status = bedOccupied[row][col] ? "[OCC]" : "[AVL]";
                System.out.println(bedLayout[row][col] + status + "  ");
            }
            System.out.println();
        }
    }
    
    boolean allBedsOccupied() {
        for(int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                if(!bedOccupied[row][col]) {
                    return false;
                }
            }
        }
    return true;
    }
    
    int getOccupiedCount() {
        int count = 0;
        for(int row = 0; row < 4; row++) {
            for(int col = 0; col < 5; col++) {
            if (bedOccupied[row][col]) {
                count++;
            }
        }
    }
        return count;
    }
    
    void printAvailableBeds(){
        System.out.println("-----Available Beds------");
        int count = 0;
        for (int row = 0; row < 4; row++) {
            for(int col = 0; col <5; col++) {
                if(!bedOccupied[row][col]){
                    System.out.print(bedLayout[row][col] + " ");
                }
            }
        }
        System.out.println("Total available beds: " + count);
    }
    
    void printOccupiedBeds(){
        System.out.println("----Occupied Beds-----");
        int count = 0;
        for(int row = 0; row < 4; row++){
            for(int col = 0; col < 5; col++) {
                if(bedOccupied[row][col]) {
                    System.out.print(bedLayout[row][col] + " ");
                    count++;
                }
            }
        }
        System.out.println("Total occupied beds: " + count);
    }
    
    void printOccupancyPercentage(){
        int occupied = getOccupiedCount();
        double percentage = (occupied * 100.0)/ totalBeds;
        System.out.println("----Ward Occupancy----");
        System.out.println("Occupied: " + occupied + "out of " + totalBeds + "beds");
        System.out.println("Occupancy rate: " + String.format("%.1f", percentage) + "%");
    }
}
