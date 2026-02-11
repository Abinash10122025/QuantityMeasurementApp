package org.example;

public class QuantityMeasurmentApp {

    public static Length demonstrateLengthAddition(Length l1, Length l2){
        return l1.add(l2);
    }
    public static void main(String[] args){

        System.out.println(demonstrateLengthAddition(new Length(1.0, LengthUnit.FEET), new Length(2.0, LengthUnit.FEET)));
        System.out.println(demonstrateLengthAddition(new Length(1.0, LengthUnit.FEET), new Length(12.0, LengthUnit.INCHES)));
        System.out.println(demonstrateLengthAddition(new Length(12.0, LengthUnit.INCHES), new Length(1.0, LengthUnit.FEET)));
        System.out.println(demonstrateLengthAddition(new Length(1.0, LengthUnit.YARDS), new Length(3.0, LengthUnit.FEET)));
        System.out.println(demonstrateLengthAddition(new Length(36.0, LengthUnit.INCHES), new Length(1.0, LengthUnit.YARDS)));
        System.out.println(demonstrateLengthAddition(new Length(2.5, LengthUnit.CENTIMETERS), new Length(1.0, LengthUnit.INCHES)));
        System.out.println(demonstrateLengthAddition(new Length(5.0, LengthUnit.FEET), new Length(2.0, LengthUnit.INCHES)));
        System.out.println(demonstrateLengthAddition(new Length(5.0, LengthUnit.FEET), new Length(-2.0, LengthUnit.FEET)));


    }
}
