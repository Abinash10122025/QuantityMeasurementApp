import org.example.QuantityMeasurmentApp;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class QuantityMeasurmentAppTest {

    @Test
    public void tesFeettEquality_SameValue(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        QuantityMeasurmentApp.Feet feet2 = new QuantityMeasurmentApp.Feet(1.0);
        assertTrue(feet1.equals(feet2));
    }
    @Test
    public void testFeetEquality_DifferentValue(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        QuantityMeasurmentApp.Feet feet2 = new QuantityMeasurmentApp.Feet(2.0);
        assertFalse(feet1.equals(feet2));
    }
    @Test
    public void testFeetEquality_NullComparison(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        assertFalse(feet1.equals(null));
    }
    @Test
    public void testFeetEquality_NonNumericInput(){
        QuantityMeasurmentApp.Feet feet1 = new QuantityMeasurmentApp.Feet(1.0);
        assertFalse(feet1.equals("feet2"));
    }
    @Test
    public void testFeetEquality_SameReference(){
        QuantityMeasurmentApp.Inche feet1 = new QuantityMeasurmentApp.Inche(1.0);
        assertTrue(feet1.equals(feet1));
    }
    @Test
    public void testIncheEquality_SameValue(){
        QuantityMeasurmentApp.Inche feet1 = new QuantityMeasurmentApp.Inche(1.0);
        QuantityMeasurmentApp.Inche feet2 = new QuantityMeasurmentApp.Inche(1.0);
        assertTrue(feet1.equals(feet2));
    }
    @Test
    public void testIncheEquality_DifferentValue(){
        QuantityMeasurmentApp.Inche feet1 = new QuantityMeasurmentApp.Inche(1.0);
        QuantityMeasurmentApp.Inche feet2 = new QuantityMeasurmentApp.Inche(2.0);
        assertFalse(feet1.equals(feet2));
    }
    @Test
    public void testIncheEquality_NullComparison(){
        QuantityMeasurmentApp.Inche feet1 = new QuantityMeasurmentApp.Inche(1.0);
        assertFalse(feet1.equals(null));
    }
    @Test
    public void testIncheEquality_NonNumericInput(){
        QuantityMeasurmentApp.Inche feet1 = new QuantityMeasurmentApp.Inche(1.0);
        assertFalse(feet1.equals("feet2"));
    }
    @Test
    public void testIncheEquality_SameReference(){
        QuantityMeasurmentApp.Inche feet1 = new QuantityMeasurmentApp.Inche(1.0);
        assertTrue(feet1.equals(feet1));
    }
}
