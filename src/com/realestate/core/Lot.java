/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.realestate.core;

// com.realestate.core is the standard naming in software dev (From Google)
// this is the abstract base class (Foundation of the whole code), 
// so like it satisfies OOP reqs ni miss

/**
 *
 * @author Admin
 */
public abstract class Lot {
    private final int blockNumber;
    private final int lotNumber;
    private final double sizeSqm;
    private final double pricePerSqm;
    private String status; 

    public Lot(int blockNumber, int lotNumber, double sizeSqm, double pricePerSqm) {
        this.blockNumber = blockNumber;
        this.lotNumber = lotNumber;
        this.sizeSqm = sizeSqm;
        this.pricePerSqm = pricePerSqm;
        this.status = "Available"; 
    }

    public abstract double calculateTotalPrice();

    public int getBlockNumber() { return blockNumber; }
    public int getLotNumber() { return lotNumber; }
    public double getSizeSqm() { return sizeSqm; }
    public double getPricePerSqm() { return pricePerSqm; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
