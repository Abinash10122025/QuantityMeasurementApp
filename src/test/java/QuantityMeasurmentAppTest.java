import org.example.Length;
import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurmentAppTest {
    private static final double EPSILON = 1e-6;

    @Test
    public void testFeetEquality(){
        //assertTrue(QuantityMeasurmentApp.demonstrateLengthComparison(1.0, Length.LengthUnit.FEET, 1.0, Length.LengthUnit.FEET));
        assertEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(1.0, Length.LengthUnit.FEET));
    }
    @Test
    public void testInchesEquality(){
        assertEquals(new Length(12.0, Length.LengthUnit.INCHES), new Length(12.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void testInchesComparison(){
        assertEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(12.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void testFeetInEquality(){
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(2.0, Length.LengthUnit.FEET));
    }
    @Test
    public void testInchesInEquality(){
        assertNotEquals(new Length(12.0, Length.LengthUnit.INCHES), new Length(13.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void testCrossUnitInequality(){
        assertNotEquals(new Length(1.0, Length.LengthUnit.YARDS), new Length(30.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void testMultipleFeetComparison(){
        assertEquals(new Length(3.0, Length.LengthUnit.FEET), new Length(36.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void yardEquals36Inches(){
        assertEquals(new Length(1.0, Length.LengthUnit.YARDS), new Length(36.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void threeFeetsEqualsOneYard(){
        assertEquals(new Length(3.0, Length.LengthUnit.FEET), new Length(1.0, Length.LengthUnit.YARDS));
    }
    @Test
    public void centimeterEqualsPoint393701Inches(){
        assertEquals(new Length(1.0, Length.LengthUnit.CENTIMETERS), new Length(0.393701, Length.LengthUnit.INCHES));
    }
    @Test
    public void thirtyPoint48CmEqualsOneFeet(){
        assertEquals(new Length(30.48, Length.LengthUnit.CENTIMETERS), new Length(1.0, Length.LengthUnit.FEET));
    }
    @Test
    public void yardNotEqualToInches(){
        assertNotEquals(new Length(1.0, Length.LengthUnit.YARDS), new Length(30.0, Length.LengthUnit.INCHES));
    }
    @Test
    public void referanceEqualitySameObject(){
        Length length = new Length(1.0, Length.LengthUnit.FEET);
        assertEquals(length, length);
    }
    @Test
    public void equalReturnsFalseForNull(){
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), null);
    }
    @Test
    public void reflexiveSymmetricAndTransitiveProperty(){
        Length a = new Length(1.0, Length.LengthUnit.YARDS);
        Length b = new Length(3.0, Length.LengthUnit.FEET);
        Length c = new Length(36.0, Length.LengthUnit.INCHES);
        assertEquals(a,b);
        assertEquals(b,c);
        assertEquals(a,c);
    }
    @Test
    public void differentValuesButSameUnitNotEqual(){
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(2.0, Length.LengthUnit.FEET));
    }
    @Test
    public void cenvertFeetToInches(){
        assertEquals(12.0, Length.convert(1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), EPSILON);
    }
    @Test
    public void cenvertInchesToFeet(){
        assertEquals(2.0, Length.convert(24.0, Length.LengthUnit.INCHES, Length.LengthUnit.FEET), EPSILON);
    }
    @Test
    public void cenvertYardToInches(){
        assertEquals(36.0, Length.convert(1.0, Length.LengthUnit.YARDS, Length.LengthUnit.INCHES), EPSILON);
    }
    @Test
    public void cenvertInchesToYard(){
        assertEquals(2.0, Length.convert(72.0, Length.LengthUnit.INCHES, Length.LengthUnit.YARDS), EPSILON);
    }
    @Test
    public void cenvertCentimeterToInches(){
        assertEquals(1.0, Length.convert(2.54, Length.LengthUnit.CENTIMETERS, Length.LengthUnit.INCHES), EPSILON);
    }
    @Test
    public void cenvertFeetToYard(){
        assertEquals(2.0, Length.convert(6.0, Length.LengthUnit.FEET, Length.LengthUnit.YARDS), EPSILON);
    }
    @Test
    public void roundTripConversionPreservesvalue(){
        double value = 5.0;
        double result = Length.convert(Length.convert(value, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), Length.LengthUnit.INCHES, Length.LengthUnit.FEET);
        assertEquals(value, result, EPSILON);
    }
    @Test
    public void cenvertZeroValue(){
        assertEquals(0.0, Length.convert(0.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), EPSILON);
    }
    @Test
    public void cenvertNegativeValue(){
        assertEquals(-12.0, Length.convert(-1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), EPSILON);
    }
    @Test
    public void invalidUnitThrows(){
        assertThrows(IllegalArgumentException.class,()-> Length.convert(1.0, null, Length.LengthUnit.INCHES));
    }
    @Test
    public void NANOrInfiniteThrows(){
        assertThrows(IllegalArgumentException.class,()-> Length.convert(Double.NaN, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,()-> Length.convert(Double.POSITIVE_INFINITY, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
    }
}














