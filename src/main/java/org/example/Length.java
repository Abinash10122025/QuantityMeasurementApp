package org.example;

public class Length {
    private final double value;
    private final LengthUnit unit;
    public enum LengthUnit{
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);
        private final double conversionFactor;
        LengthUnit(double conversionFactor){
            this.conversionFactor = conversionFactor;
        }
        public double getConversionFactor(){
            return conversionFactor;
        }
    }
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
    private double toBaseUnitInches(){
        return round(value * unit.getConversionFactor());
    }
    public Length convertTo(LengthUnit targetUnit){
        if(targetUnit == null){
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double inches = toBaseUnitInches();
        double converted = inches / targetUnit.getConversionFactor();
        return new Length(round(converted), targetUnit);
    }
    public static double convert(double value, LengthUnit fromUnit, LengthUnit toUnit){
        if(!Double.isFinite(value)){
            throw new IllegalArgumentException("Value must be a finite number");
        }
        if(fromUnit == null || toUnit == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }
        double inches = value* fromUnit.getConversionFactor();
        return round(inches / toUnit.getConversionFactor());
    }
    /*private double convertToBaseUnit(){
        return value * unit.getConversionFactor();
    }
    public boolean compare(Length that){
        return Double.compare(this.convertToBaseUnit(), that.convertToBaseUnit()) == 0;
    }*/
    @Override
    public boolean equals(Object obj){
        /*if(this.getClass() != obj.getClass()){
            return false;
        }*/
        if(this == obj){
            return true;
        }
        if (!(obj instanceof Length)){
            return false;
        }
        Length other = (Length) obj;
        return Double.compare(this.toBaseUnitInches(), other.toBaseUnitInches()) == 0;
    }
    @Override
    public int hashCode(){
        return Double.hashCode(toBaseUnitInches());
    }
    @Override
    public String toString(){
        return "Length{"+value+" "+unit+"}";
    }
    private static double round(double value){
        return Math.round(value*100.0) / 100.0;
    }
}
