package org.example;

public enum LengthUnit{
    FEET(12.0),
    INCHES(1.0),
    YARDS(36.0),
    CENTIMETERS(0.393701);
    private final double toInchesFactor;
    LengthUnit(double toInchesFactor){
        this.toInchesFactor = toInchesFactor;
    }
    public double toBase(double value){
        return value * toInchesFactor;
    }
    public double fromBase( double baseValue){
        return baseValue / toInchesFactor;
    }
}
