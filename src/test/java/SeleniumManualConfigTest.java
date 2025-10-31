import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SeleniumManualConfigTest {
    private static WebDriver driver;
    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
    }
    @Test
    public void testGoogleTitle(){
        driver.get("https://www.google.com");
       Assert.assertEquals("Google", driver.getTitle());
    }
    @AfterEach
    public  void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
