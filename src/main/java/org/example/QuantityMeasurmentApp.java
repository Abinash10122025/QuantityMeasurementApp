package org.example;

public class QuantityMeasurmentApp {

    public static boolean demonstrateLengthEquility(Length l1, Length l2){
        return l1.equals(l2);
    }

    private static void demonstrateFeetInchesComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(1.0, Length.LengthUnit.INCHES);
        System.out.println("Input : Quantity(1.0, \"feet\") and Quantity(12.0, \"inches\")");
        System.out.println("Output : Equal ("+demonstrateLengthEquility(feet,inches)+")");
    }

    private static void demonstrateInchesEquality() {
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);
        System.out.println("Input : Quantity(1.0, \"inches\") and Quantity(1.0, \"inches\")");
        System.out.println("Output : Equal ("+demonstrateLengthEquility(inches1,inches2)+")");
    }

    private static void demonstrateFeetEquality() {
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
        System.out.println("Input : Quantity(1.0, \"feet\") and Quantity(1.0, \"feet\")");
        System.out.println("Output : Equal ("+demonstrateLengthEquility(feet1,feet2)+")");
    }
    public static void main(String[] args){
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();

    }
}
