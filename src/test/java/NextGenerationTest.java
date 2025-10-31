import org.example.Calculator;
import org.junit.jupiter.api.Test;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class NextGenerationTest {
    Calculator calc = new Calculator();
    @Test
    @AfterTest
    public void testDivision() {
        Assert.assertEquals(calc.divide(10, 2), 5);
        System.out.println( calc.divide(10, 2));
    }
    @Test
    @BeforeTest
    public void testMultiply() {
        Assert.assertEquals(calc.multiply(10, 2), 20);
        System.out.println( calc.multiply(10, 2));
    }
}
