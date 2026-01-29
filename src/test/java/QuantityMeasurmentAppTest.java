import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class QuantityMeasurmentAppTest {

    @Test
    public void testEquality_SameValue(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        QuantityMeasurmentApp.Feet feet2 = new QuantityMeasurmentApp.Feet(1.0);
        assertTrue(feet1.equals(feet2));
    }
    @Test
    public void testEquality_DifferentValue(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        QuantityMeasurmentApp.Feet feet2 = new QuantityMeasurmentApp.Feet(2.0);
        assertFalse(feet1.equals(feet2));
    }
    @Test
    public void testEquality_NullComparison(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        assertFalse(feet1.equals(null));
    }
    @Test
    public void testEquality_NonNumericInput(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        assertFalse(feet1.equals("feet2"));
    }
    @Test
    public void testEquality_SameReference(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        assertTrue(feet1.equals(feet1));
    }
}
