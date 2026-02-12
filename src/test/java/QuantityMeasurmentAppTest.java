import org.example.Length;
import org.example.LengthUnit;
import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurmentAppTest {
    private static final double EPSILON = 0.001;

    @Test
    public void testAddition_ExplictTargetUnit_Feet(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.FEET);
        assertEquals(2.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_Inches(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.INCHES);
        assertEquals(24.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_Centimeters(){
        Length l1 = new Length(1.0, LengthUnit.INCHES);
        Length l2 = new Length(1.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.CENTIMETERS);
        assertEquals(5.08, result.getValue(), EPSILON);
        assertEquals(LengthUnit.CENTIMETERS, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_Yards(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.YARDS);
        assertEquals(0.667, result.getValue(), EPSILON);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_SameAsFirstOperand(){
        Length l1 = new Length(2.0, LengthUnit.YARDS);
        Length l2 = new Length(3.0, LengthUnit.FEET);
        Length result = l1.add(l2, LengthUnit.YARDS);
        assertEquals(3.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_SameAsSecondOperand(){
        Length l1 = new Length(2.0, LengthUnit.YARDS);
        Length l2 = new Length(3.0, LengthUnit.FEET);
        Length result = l1.add(l2, LengthUnit.FEET);
        assertEquals(9.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_Comutativity(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length r1 = l1.add(l2, LengthUnit.YARDS);
        Length r2 = l2.add(l1, LengthUnit.YARDS);
        assertEquals(r1.getValue(), r2.getValue(), EPSILON);
        assertEquals(r1.getUnit(), r2.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_withZero(){
        Length l1 = new Length(5.0, LengthUnit.FEET);
        Length l2 = new Length(0.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.YARDS);
        assertEquals(1.667, result.getValue(), EPSILON);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_NegativeValues(){
        Length l1 = new Length(5.0, LengthUnit.FEET);
        Length l2 = new Length(-2.0, LengthUnit.FEET);
        Length result = l1.add(l2, LengthUnit.INCHES);
        assertEquals(36.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_NullTargetUnit() {
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        assertThrows(IllegalArgumentException.class, () -> l1.add(l2, null));
    }
    @Test
    public void testAddition_ExplictTargetUnit_LargeToSmallScale(){
        Length l1 = new Length(1000.0, LengthUnit.FEET);
        Length l2 = new Length(500.0, LengthUnit.FEET);
        Length result = l1.add(l2, LengthUnit.INCHES);
        assertEquals(18000.0, result.getValue(), EPSILON);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_SmallToLargeScale(){
        Length l1 = new Length(12, LengthUnit.INCHES);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.YARDS);
        assertEquals(0.667, result.getValue(), EPSILON);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }
    @Test
    public void testAddition_ExplictTargetUnit_AllUnitCombinations(){
        for(LengthUnit unit1 : LengthUnit.values()){
            for(LengthUnit unit2 : LengthUnit.values()){
                for(LengthUnit target : LengthUnit.values()){

                    Length l1 = new Length(12.0, unit1);
                    Length l2 = new Length(3.0, unit2);
                    Length result = l1.add(l2, target);
                    assertNotNull(result);
                    assertEquals(target, result.getUnit());
                }
            }
        }
    }
    @Test
    public void testAddition_ExplictTargetUnit_PrecisionTolerancr(){
        Length l1 = new Length(2.54, LengthUnit.CENTIMETERS);
        Length l2 = new Length(1.0, LengthUnit.INCHES);
        Length result = l1.add(l2, LengthUnit.CENTIMETERS);
        assertEquals(5.08, result.getValue(), EPSILON);
    }
}














