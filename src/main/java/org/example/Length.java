package org.example;

import java.util.Objects;

public class Length {
    private final double value;
    private final LengthUnit unit;
    private static final double EPSILON = 0.000001;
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
        if(other == null){
            throw new IllegalArgumentException("Other length cannot be null");
        }
        double thisInBase = unit.toBase(this.value);
        double otherInBase = other.unit.toBase(other.value);
        double sumInBase = thisInBase + otherInBase ;
        double resultValue = unit.fromBase(sumInBase);
        return new Length(round(resultValue),this.unit);
    }
    public Length convertTo(LengthUnit targetUnit){
        if(targetUnit == null){
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double baseValue = unit.toBase(this.value);
        double converted = targetUnit.fromBase(baseValue);
        return new Length(round(converted), targetUnit);
    }
    @Override
    public boolean equals(Object obj){
        if(this.getClass() != obj.getClass()){
            return false;
        }
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if (!(obj instanceof Length)){
            return false;
        }
        Length length = (Length) obj;
        double baseThis = unit.toBase(this.value);
        double baseThat = length.unit.toBase(length.value);
        return Math.abs(baseThis - baseThat) < EPSILON;
    }
    @Override
    public int hashCode(){
        return Objects.hash(round(unit.toBase(value)));
    }
    private double round(double val){
        return Math.round(val * 1000.0) / 1000.0;
    }
    @Override
    public String toString(){
        return "Quantity ( "+value+", "+unit+" ) ";
    }
}
