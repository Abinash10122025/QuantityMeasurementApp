package org.example;

public class QuantityMeasurmentApp {

    public static boolean demonstrateLengthEquility(Length l1, Length l2){
        return l1.equals(l2);
    }

    public static boolean demonstrateLengthComparison(double value1, Length.LengthUnit unit1, double value2, Length.LengthUnit unit2){

        Length length1 = new Length(value1, unit1);
        Length length2 = new Length(value2, unit2);
        System.out.println("Input : Quantity(" + value1 + ","+ unit1 + ") and Quantity(" + value2 + ","+ unit2 + ")");
        System.out.println("Output : Equal ("+demonstrateLengthEquility(length1,length2)+")\n");
        //return length1.equals(length2);
        //return demonstrateLengthEquility(length1,length2);
        return demonstrateLengthEquility(length1,length2);
    }

    public static Length demonstrateLengthConversion(double value, Length.LengthUnit from, Length.LengthUnit to){

        Length length = new Length(value, from);
        return length.convertTo( to);
    }

    public static Length demonstrateLengthConversion(Length length, Length.LengthUnit targetUnit){

        return length.convertTo(targetUnit);
    }
    public static void main(String[] args){


        demonstrateLengthComparison(1.0, Length.LengthUnit.YARDS,3.0, Length.LengthUnit.FEET);
        demonstrateLengthComparison(1.0, Length.LengthUnit.YARDS,36.0, Length.LengthUnit.INCHES);
        demonstrateLengthComparison(2.0, Length.LengthUnit.YARDS,2.0, Length.LengthUnit.YARDS);
        demonstrateLengthComparison(2.0, Length.LengthUnit.CENTIMETERS,2.0, Length.LengthUnit.CENTIMETERS);
        demonstrateLengthComparison(1.0, Length.LengthUnit.CENTIMETERS, 0.393701, Length.LengthUnit.INCHES);
        System.out.println("Equality Checks");
        System.out.println(new Length(1.0, Length.LengthUnit.YARDS).equals(new Length(3.0, Length.LengthUnit.FEET)));
        System.out.println(new Length(1.0, Length.LengthUnit.YARDS).equals(new Length(36.0, Length.LengthUnit.INCHES)));
        System.out.println(new Length(1.0, Length.LengthUnit.FEET).equals(new Length(2.0, Length.LengthUnit.FEET)));
        System.out.println("Conversion API");
        System.out.println("1 feet to inches = " + demonstrateLengthConversion(1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
        System.out.println("3 yards to feet = " + demonstrateLengthConversion(3.0, Length.LengthUnit.YARDS
                , Length.LengthUnit.FEET));
        System.out.println("36 inches to yard = " + demonstrateLengthConversion(36.0, Length.LengthUnit.INCHES, Length.LengthUnit.YARDS));
        System.out.println("1 cm to inches = " + demonstrateLengthConversion(1.0, Length.LengthUnit.CENTIMETERS, Length.LengthUnit.INCHES));
        System.out.println("Instance Conversion");
        Length length = new Length(2.0, Length.LengthUnit.YARDS);
        System.out.println(length+"  " + demonstrateLengthConversion(length, Length.LengthUnit.INCHES));


    }
}
