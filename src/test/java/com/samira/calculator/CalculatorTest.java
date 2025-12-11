package com.samira.calculator;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class CalculatorTest {
@Test
    public void testAddition(){
        Calculator calculator = new Calculator();
        int result = calculator.add(3,2);
        assertEquals(5,result, "2 + 3 doit etre egal a 5");
    }
    @Test
    public void testDivision(){
        Calculator calculator = new Calculator();
        int result = calculator.divide(6,2);
        assertEquals(3,result, "6 /2 doit etre egal a 3");
    }
}
