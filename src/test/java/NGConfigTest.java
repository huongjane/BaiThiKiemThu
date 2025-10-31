import org.example.Calculator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NGConfigTest {
    @Test
    public  void testAdd(){
        Calculator calc = new Calculator();
        Assert.assertEquals(30, calc.add(10, 20));
    }
}
