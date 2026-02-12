package org.example;

import java.util.Objects;

public class Length {
    private final double value;
    private final LengthUnit unit;
    private static final double EPSILON = 1e-6;
    public Length(double value, LengthUnit unit){
        if(!Double.isFinite(value)){
            throw new IllegalArgumentException("Number must be a finite number");
        }
        if(unit == null){
            throw new IllegalArgumentException("Unit can't be null");
        }
        this.value = value;
        this.unit = unit;
    }
    public double getValue(){
        return value;
    }
    public LengthUnit getUnit(){
        return unit;
    }
    public Length add(Length other){
            return add(other, this.unit);
        }
    public Length add(Length other, LengthUnit targetUnit){
        if(other == null || targetUnit == null){
            throw new IllegalArgumentException("Invalid Input");
        }
        double thisInches = this.unit.toInches(this.value);
        double otherInches = other.unit.toInches(other.value);
        double sumInches = thisInches + otherInches ;
        double targetValue = targetUnit.fromInches(sumInches);
        return new Length(round(targetValue),targetUnit);
    }
    /*public Length convertTo(LengthUnit targetUnit){
        if(targetUnit == null){
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double baseValue = unit.toBase(this.value);
        double converted = targetUnit.fromBase(baseValue);
        return new Length(round(converted), targetUnit);
    }*/
    @Override
    public boolean equals(Object obj){
        /*if(this.getClass() != obj.getClass()){
            return false;
        }*/
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if (!(obj instanceof Length)){
            return false;
        }
        Length that = (Length) obj;
        double thisInches = this.unit.toInches(this.value);
        double thatInches = that.unit.toInches(that.value);
        return Math.abs(thisInches - thisInches) < EPSILON;
    }
    @Override
    public int hashCode(){
        return Objects.hash(round(unit.toInches(value)));
    }
    private double round(double val){
        return Math.round(val * 1000.0) / 1000.0;
    }
    @Override
    public String toString(){
        return "Quantity ( "+value+", "+unit+" ) ";
    }
}
