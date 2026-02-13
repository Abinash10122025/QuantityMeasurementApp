import org.example.Length;
import org.example.LengthUnit;
import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.example.QuantityMeasurmentApp.*;
import static org.junit.Assert.*;

public class QuantityMeasurmentAppTest {
    private static final double EPSILON = 0.0001;
    /* =========================================================
       1–4 : LengthUnit Enum Constants
       ========================================================= */
    @Test
    public void testLengthUnitEnum_FeetConstant() {
        assertEquals(12.0, LengthUnit.FEET.getConversionFactor(), EPSILON);
    }
    @Test
    public void testLengthUnitEnum_InchesConstant() {
        assertEquals(1.0, LengthUnit.INCHES.getConversionFactor(), EPSILON);
    }
    @Test
    public void testLengthUnitEnum_YardsConstant() {
        assertEquals(36.0, LengthUnit.YARDS.getConversionFactor(), EPSILON);
    }
    @Test
    public void testLengthUnitEnum_CentimetersConstant() {
        assertEquals(0.393701, LengthUnit.CENTIMETERS.getConversionFactor(), EPSILON);
    }
    /* =========================================================
       5–8 : Convert TO Base Unit (Inches)
       ========================================================= */
    @Test
    public void testConvertToBaseUnit_FeetToInches() {
        assertEquals(60.0, LengthUnit.FEET.toInches(5.0), EPSILON);
    }
    @Test
    public void testConvertToBaseUnit_InchesToInches() {
        assertEquals(12.0, LengthUnit.INCHES.toInches(12.0), EPSILON);
    }
    @Test
    public void testConvertToBaseUnit_YardsToInches() {
        assertEquals(36.0, LengthUnit.YARDS.toInches(1.0), EPSILON);
    }
    @Test
    public void testConvertToBaseUnit_CentimetersToInches() {
        assertEquals(12.0, LengthUnit.CENTIMETERS.toInches(30.48), EPSILON);
    }
    /* =========================================================
       9–12 : Convert FROM Base Unit (Inches)
       ========================================================= */
    @Test
    public void testConvertFromBaseUnit_InchesToFeet() {
        assertEquals(1.0, LengthUnit.FEET.fromInches(12.0), EPSILON);
    }
    @Test
    public void testConvertFromBaseUnit_InchesToInches() {
        assertEquals(12.0, LengthUnit.INCHES.fromInches(12.0), EPSILON);
    }
    @Test
    public void testConvertFromBaseUnit_InchesToYards() {
        assertEquals(1.0, LengthUnit.YARDS.fromInches(36.0), EPSILON);
    }
    @Test
    public void testConvertFromBaseUnit_InchesToCentimeters() {
        assertEquals(30.48, LengthUnit.CENTIMETERS.fromInches(12.0), EPSILON);
    }
    /* =========================================================
       13 : Equality
       ========================================================= */
    @Test
    public void testQuantityLengthRefactored_Equality() {
        Length oneFoot = new Length(1.0, LengthUnit.FEET);
        Length twelveInches = new Length(12.0, LengthUnit.INCHES);
        assertTrue(oneFoot.equals(twelveInches));
    }
    /* =========================================================
       14 : convertTo()
       ========================================================= */
    @Test
    public void testQuantityLengthRefactored_ConvertTo() {
        Length oneFoot = new Length(1.0, LengthUnit.FEET);
        Length result = oneFoot.convertTo(LengthUnit.INCHES);
        assertEquals(12.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }
    /* =========================================================
       15 : add() same target
       ========================================================= */
    @Test
    public void testQuantityLengthRefactored_Add() {
        Length oneFoot = new Length(1.0, LengthUnit.FEET);
        Length twelveInches = new Length(12.0, LengthUnit.INCHES);
        Length result = oneFoot.add(twelveInches, LengthUnit.FEET);
        assertEquals(2.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }
    /* =========================================================
       16 : add() with explicit target unit
       ========================================================= */
    @Test
    public void testQuantityLengthRefactored_AddWithTargetUnit() {
        Length oneFoot = new Length(1.0, LengthUnit.FEET);
        Length twelveInches = new Length(12.0, LengthUnit.INCHES);
        Length result = oneFoot.add(twelveInches, LengthUnit.YARDS);
        assertEquals(0.667, result.getValue(), 0.01);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }
    /* =========================================================
       17 : Null Unit
       ========================================================= */
    @Test(expected = IllegalArgumentException.class)
    public void testQuantityLengthRefactored_NullUnit() {
        new Length(1.0, null);
    }
    /* =========================================================
       18 : Invalid Value
       ========================================================= */
    @Test(expected = IllegalArgumentException.class)
    public void testQuantityLengthRefactored_InvalidValue() {
        new Length(Double.NaN, LengthUnit.FEET);
    }
    /* =========================================================
       19–22 : Backward Compatibility (Core behaviors)
       ========================================================= */
    @Test
    public void testBackwardCompatibility_UC1EqualityTests() {
        assertTrue(new Length(36.0, LengthUnit.INCHES)
                .equals(new Length(1.0, LengthUnit.YARDS)));
    }
    @Test
    public void testBackwardCompatibility_UC5ConversionTests() {
        Length length = new Length(1.0, LengthUnit.YARDS);
        Length result = length.convertTo(LengthUnit.FEET);
        assertEquals(3.0, result.getValue(), EPSILON);
    }
    @Test
    public void testBackwardCompatibility_UC6AdditionTests() {
        Length l1 = new Length(1.0, LengthUnit.YARDS);
        Length l2 = new Length(3.0, LengthUnit.FEET);
        Length result = l1.add(l2, LengthUnit.YARDS);
        assertEquals(2.0, result.getValue(), EPSILON);
    }
    @Test
    public void testBackwardCompatibility_UC7AdditionWithTargetUnitTests() {
        Length l1 = new Length(2.0, LengthUnit.INCHES);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.YARDS);
        assertEquals(0.389, result.getValue(), 0.01);
    }
    /* =========================================================
       23 : Architectural Scalability
       ========================================================= */
    @Test
    public void testArchitecturalScalability_MultipleCategories() {
        // Simple validation that enum is independent and standalone
        assertNotNull(LengthUnit.FEET);
        assertNotNull(LengthUnit.INCHES);
    }
    /* =========================================================
       24 : Round Trip Conversion
       ========================================================= */
    @Test
    public void testRoundTripConversion_RefactoredDesign() {
        Length original = new Length(5.0, LengthUnit.FEET);
        Length converted = original.convertTo(LengthUnit.CENTIMETERS);
        Length back = converted.convertTo(LengthUnit.FEET);
        assertEquals(original.getValue(), back.getValue(), 0.01);
    }
    /* =========================================================
       25 : Enum Immutability
       ========================================================= */
    @Test
    public void testUnitImmutability() {
        assertTrue(LengthUnit.FEET instanceof Enum);
        assertTrue(LengthUnit.INCHES instanceof Enum);
    }
}















