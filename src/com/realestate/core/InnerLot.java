/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.realestate.core;

/**
 *
 * @author Admin
 */
public class InnerLot extends Lot {
    public InnerLot(int blockNumber, int lotNumber, double sizeSqm, double pricePerSqm) {
        super(blockNumber, lotNumber, sizeSqm, pricePerSqm);
    }

    @Override
    public double calculateTotalPrice() {
        return getSizeSqm() * getPricePerSqm();
    }
}
