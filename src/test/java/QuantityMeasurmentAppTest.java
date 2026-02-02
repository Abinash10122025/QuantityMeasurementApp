import org.example.Length;
import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurmentAppTest {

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
    }
    @Test
    public void testEquality_SameReference(){
        Length length = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(length.equals(length));
    }
    @Test
    public void testEquality_NullComparison(){
        Length length = new Length(1.0, Length.LengthUnit.FEET);
        assertFalse(length.equals(null));
    }
    @Test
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
    }
}
