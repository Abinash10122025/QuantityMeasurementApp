package org.example;
import org.example.Length.*;

public class QuantityMeasurmentApp {

   /* public static Length demonstrateLengthAddition(Length l1, Length l2){
        return l1.add(l2);
    }*/
    public static void main(String[] args){

        System.out.println(add(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCHES, LengthUnit.FEET));
        System.out.println(add(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCHES, LengthUnit.INCHES));
        System.out.println(add(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCHES, LengthUnit.YARDS));
        System.out.println(add(1.0, LengthUnit.YARDS, 3.0, LengthUnit.FEET, LengthUnit.YARDS));
        System.out.println(add(36.0, LengthUnit.INCHES, 1.0, LengthUnit.YARDS, LengthUnit.FEET));
        System.out.println(add(2.54, LengthUnit.CENTIMETERS, 1.0, LengthUnit.INCHES, LengthUnit.CENTIMETERS));
        System.out.println(add(5.0, LengthUnit.FEET, 0.0, LengthUnit.INCHES, LengthUnit.YARDS));
        System.out.println(add(5.0, LengthUnit.FEET, -2.0, LengthUnit.FEET, LengthUnit.INCHES));

    }
    public static Length add(double v1, LengthUnit u1, double v2, LengthUnit u2, LengthUnit targetUnit){
        Length l1 = new Length(v1, u1);
        Length l2 = new Length(v2, u2);
        return l1.add(l2, targetUnit);
    }
}
