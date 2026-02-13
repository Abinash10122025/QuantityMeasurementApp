package org.example;
import org.example.Length.*;

public class QuantityMeasurmentApp {

    public static boolean demonstrateLengthEquality(Length l1, Length l2){
        return l1.equals(l2);
    }

    public static boolean demonstrateLengthComparison(double value1, LengthUnit unit1, double value2, LengthUnit unit2) {

        Length length1 = new Length(value1, unit1);
        Length length2 = new Length(value2, unit2);
        return length1.equals(length2);
    }
    public static Length demonstrateLengthConversion(double value, LengthUnit from, LengthUnit to){

        Length length = new Length(value, from);
        return length.convertTo( to);
    }
    public static Length demonstrateLengthConversion(Length length, LengthUnit targetUnit) {

        return length.convertTo(targetUnit);
    }
    public static Length demonstrateLengthAddition(Length length1, Length length2, LengthUnit targetUnit){

        return length1.add(length2, targetUnit);
    }
    public static void main(String[] args){


        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        System.out.println(demonstrateLengthConversion(l1, LengthUnit.INCHES));
        System.out.println(demonstrateLengthAddition(l1, l2, LengthUnit.FEET));
        System.out.println(demonstrateLengthEquality(new Length(36.0, LengthUnit.INCHES), new Length(1.0, LengthUnit.YARDS)));

        System.out.println(
                "Input: Quantity(1.0, FEET).convertTo(INCHES) -> Output: " +
                        new Length(1.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES)
        );
        System.out.println(
                "Input: Quantity(1.0, FEET).add(Quantity(12.0, INCHES), FEET) -> Output: " +
                        new Length(1.0, LengthUnit.FEET)
                                .add(new Length(12.0, LengthUnit.INCHES), LengthUnit.FEET)
        );
        System.out.println(
                "Input: Quantity(36.0, INCHES).equals(Quantity(1.0, YARDS)) -> Output: " +
                        new Length(36.0, LengthUnit.INCHES)
                                .equals(new Length(1.0, LengthUnit.YARDS))
        );
        System.out.println(
                "Input: Quantity(1.0, YARDS).add(Quantity(3.0, FEET), YARDS) -> Output: " +
                        new Length(1.0, LengthUnit.YARDS)
                                .add(new Length(3.0, LengthUnit.FEET), LengthUnit.YARDS)
        );
        System.out.println(
                "Input: Quantity(2.54, CENTIMETERS).convertTo(INCHES) -> Output: " +
                        new Length(2.54, LengthUnit.CENTIMETERS)
                                .convertTo(LengthUnit.INCHES) + " (within epsilon)"
        );
        System.out.println(
                "Input: Quantity(5.0, FEET).add(Quantity(0.0, INCHES), FEET) -> Output: " +
                        new Length(5.0, LengthUnit.FEET)
                                .add(new Length(0.0, LengthUnit.INCHES), LengthUnit.FEET)
        );
        System.out.println(
                "Input: LengthUnit.FEET.convertToBaseUnit(12.0) -> Output: " +
                        LengthUnit.FEET.toInches(12.0)
        );
        System.out.println(
                "Input: LengthUnit.INCHES.convertToBaseUnit(12.0) -> Output: " +
                        LengthUnit.INCHES.toInches(12.0)
        );
        System.out.println(
           "Input: Quantity(1.0, FEET).convertTo(INCHES) -> Output: " +
                   new Length(1.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES)
       );
               System.out.println(
           "Input: Quantity(1.0, FEET).add(Quantity(12.0, INCHES), FEET) -> Output: " +
                   new Length(1.0, LengthUnit.FEET)
               .add(new Length(12.0, LengthUnit.INCHES), LengthUnit.FEET)
        );
        System.out.println(
           "Input: Quantity(36.0, INCHES).equals(Quantity(1.0, YARDS)) -> Output: " +
                   new Length(36.0, LengthUnit.INCHES)
               .equals(new Length(1.0, LengthUnit.YARDS))
        );
        System.out.println(
           "Input: Quantity(1.0, YARDS).add(Quantity(3.0, FEET), YARDS) -> Output: " +
                   new Length(1.0, LengthUnit.YARDS)
               .add(new Length(3.0, LengthUnit.FEET), LengthUnit.YARDS)
        );
        System.out.println(
           "Input: Quantity(2.54, CENTIMETERS).convertTo(INCHES) -> Output: " +
                   new Length(2.54, LengthUnit.CENTIMETERS)
               .convertTo(LengthUnit.INCHES) + " (within epsilon)"
        );
        System.out.println(
           "Input: Quantity(5.0, FEET).add(Quantity(0.0, INCHES), FEET) -> Output: " +
                   new Length(5.0, LengthUnit.FEET)
               .add(new Length(0.0, LengthUnit.INCHES), LengthUnit.FEET)
        );
        System.out.println(
           "Input: LengthUnit.FEET.convertToBaseUnit(12.0) -> Output: " +
           LengthUnit.FEET.toInches(12.0)
       );
               System.out.println(
           "Input: LengthUnit.INCHES.convertToBaseUnit(12.0) -> Output: " +
           LengthUnit.INCHES.toInches(12.0)
       );
    }
}
