import org.example.Length;
import org.example.LengthUnit;
import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurmentAppTest {
    private static final double EPSILON = 1e-6;

    @Test
    public void testAddition_SameUnit_FeetPlusFeet(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(2.0, LengthUnit.FEET);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(3.0, LengthUnit.FEET)));
    }
    @Test
    public void testAddition_SameUnit_InchPlusInch(){
        Length l1 = new Length(6.0, LengthUnit.INCHES);
        Length l2 = new Length(6.0, LengthUnit.INCHES);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(12.0, LengthUnit.INCHES)));
    }
    @Test
    public void testAddition_CrossUnit_FeetPlusInches(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(2.0, LengthUnit.FEET)));
    }
    @Test
    public void testAddition_Crossnit_InchesPlusFeet(){
        Length l1 = new Length(12.0, LengthUnit.INCHES);
        Length l2 = new Length(1.0, LengthUnit.FEET);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(24.0, LengthUnit.INCHES)));
    }
    @Test
    public void testAddition_CrossUnit_YardPlusFeet(){
        Length l1 = new Length(1.0, LengthUnit.YARDS);
        Length l2 = new Length(3.0, LengthUnit.FEET);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(2.0, LengthUnit.YARDS)));
    }
    @Test
    public void testAddition_CrossUnit_CentimeterPlusInches(){
        Length l1 = new Length(2.54, LengthUnit.CENTIMETERS);
        Length l2 = new Length(1.0, LengthUnit.INCHES);
        Length result = l1.add(l2);
        assertEquals(5.08,result.convertTo(LengthUnit.CENTIMETERS).getValue(), EPSILON);
    }
    @Test
    public void testAddition_commutativity(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);
        Length result1 = l1.add(l2);
        Length result2 = l2.add(l1);
        assertTrue(result1.equals(result2));
    }
    @Test
    public void testAddition_withZero(){
        Length l1 = new Length(5.0, LengthUnit.FEET);
        Length l2 = new Length(0.0, LengthUnit.INCHES);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(5.0, LengthUnit.FEET)));
    }
    @Test
    public void testAddition_NegativeValues(){
        Length l1 = new Length(5.0, LengthUnit.FEET);
        Length l2 = new Length(-2.0, LengthUnit.FEET);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(3.0, LengthUnit.FEET)));
    }
    @Test
    public void testAddition_NullSecondOperand(){
        Length l1 = new Length(1.0, LengthUnit.FEET);
        assertThrows(IllegalArgumentException.class, ()->l1.add(null));
    }
    @Test
    public void testAddition_LargeValues(){
        Length l1 = new Length(1e6, LengthUnit.FEET);
        Length l2 = new Length(1e6, LengthUnit.FEET);
        Length result = l1.add(l2);
        assertTrue(result.equals(new Length(2e6, LengthUnit.FEET)));
    }
    @Test
    public void testAddition_SameValues(){
        Length l1 = new Length(0.001, LengthUnit.FEET);
        Length l2 = new Length(0.002, LengthUnit.FEET);
        Length result = l1.add(l2);
        assertEquals(0.003, result.getValue(), EPSILON);
    }
}














