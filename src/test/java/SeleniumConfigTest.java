import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SeleniumConfigTest {
    private WebDriver driver;
    @BeforeTest
    public void setupDriver()
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }
    @Test
    public void testGoogleTitle(){
        driver.get("https://www.google.com");
        Assert.assertEquals("Google", driver.getTitle());
    }
    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
