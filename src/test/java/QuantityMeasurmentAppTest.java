import org.example.Length;
import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurmentAppTest {

    @Test
    public void testEquality_YardToYard_SameValue() {
        Length yard1 = new Length(1.0, Length.LengthUnit.YARDS);
        Length yard2 = new Length(1.0, Length.LengthUnit.YARDS);
        assertTrue(yard1.equals(yard2));
    }
    @Test
        public void testEquality_YardToYard_DifferentValue(){
            Length yard1 = new Length(1.0, Length.LengthUnit.YARDS);
            Length yard2 = new Length(2.0, Length.LengthUnit.YARDS);
            assertFalse(yard1.equals(yard2));
    }
    @Test
    public void testEquality_FeetToFeet_SameValue(){
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(feet1.equals(feet2));
    }
    @Test
    public void testEquality_InchToInch_SameValue(){
        Length inch1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inch2 = new Length(1.0, Length.LengthUnit.INCHES);
        assertTrue(inch1.equals(inch2));
    }
    @Test
    public void testEquality_YardToFeet_EquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        assertTrue(yard.equals(feet));
    }
    @Test
    public void testEquality_FeetToYard_EquivalentValue(){
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        assertTrue(feet.equals(yard));
    }
    @Test
    public void testEquality_YardToInch_EquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(yard.equals(inches));
    }
    @Test
    public void testEquality_InchToYard_EquivalentValue(){
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        assertTrue(inches.equals(yard));
    }
    @Test
    public void testEquality_YardToFeet_NonEquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(2.0, Length.LengthUnit.FEET);
        assertFalse(yard.equals(feet));
    }
    @Test
    public void testEquality_CentimeterToInch_EquivalentValue(){
        Length cm = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length inches = new Length(0.393701, Length.LengthUnit.INCHES);
        assertTrue(cm.equals(inches));
    }
    @Test
    public void testEquality_CentimeterToFeet_NonEquivalentValue(){
        Length cm = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        assertFalse(cm.equals(feet));
    }/*
    @Test
    public void testEquality_FeetToInch_EquivalentValue(){
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        assertTrue(feet.equals(inches));
    }
    @Test
    public void testEquality_InchToFeet_EquivalentValue(){
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(feet.equals(inches));
    }
    @Test
    public void testEquality_FeetToFeet_DifferentValue(){
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(feet1.equals(feet2));
    }
    @Test
    public void testEquality_InchToInch_DifferentValue(){
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(2.0, Length.LengthUnit.INCHES);
        assertFalse(inches1.equals(inches2));
    }*/
    @Test
    public void testEquality_SameReference(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        assertTrue(yard.equals(yard));
    }
    @Test
    public void testEquality_NullComparison(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        assertFalse(yard.equals(null));
    }
    @Test
    public void testEquality_ReflexiveSymmetricAndTransitive(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(yard.equals(yard));
        assertTrue(yard.equals(feet));
        assertTrue(feet.equals(yard));
        assertTrue(yard.equals(feet));
        assertTrue(feet.equals(inches));
        assertTrue(yard.equals(inches));
    }
    @Test
    public void testEquality_DifferentValueSameUnit_NotEqual(){
        Length cm1 = new Length(10.0, Length.LengthUnit.CENTIMETERS);
        Length cm2= new Length(20.0, Length.LengthUnit.CENTIMETERS);
        assertFalse(cm1.equals(cm2));
    }
    @Test
    public void testEquality_AllUnits_ComplexScenario(){
        Length yard = new Length(2.0, Length.LengthUnit.YARDS);
        Length feet = new Length(6.0, Length.LengthUnit.FEET);
        Length inches = new Length(72.0, Length.LengthUnit.INCHES);
        assertTrue(yard.equals(feet));
        assertTrue(feet.equals(inches));
        assertTrue(yard.equals(inches));
    }

    /*@Test
    public void testEquality_DifferentTypr(){
        Length length = new Length(1.0, Length.LengthUnit.FEET);
        String other = "1.0 feet";
        assertFalse(length.equals(other));
    }
    @Test
    public void testEquality_NullUnit(){
        assertThrows(NullPointerException.class, () ->{
            new Length(1.0, null);
        });
    }*/
}
