package onluyen;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class AuthenicationTest {
    private static WebDriver driver;
    @BeforeAll
    public static void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @ParameterizedTest
    @CsvSource({
            "Nguyễn Tường Minh, minhnt20@gmail.com,minhnt3@1234"
    })
    public void registration(String name, String email, String password) {
        driver.get("http://hoctotlamhay.vn/register");
        WebElement nameFiel = driver.findElement(By.id("name"));
        WebElement emailFiel = driver.findElement(By.id("user_email"));
        WebElement passwordFiel = driver.findElement(By.id("password"));
        WebElement submitButton;
        submitButton = By.xpath("//button[contains(text(),'Đăng ký')]").findElement(driver);
        nameFiel.sendKeys(name);
        emailFiel.sendKeys(email);
        passwordFiel.sendKeys(password);
        submitButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlToBe("https://hoctotlamhay.vn/")
        ));
        //Kiểm tra
        String url = driver.getCurrentUrl();
        Assert.assertEquals("https://hoctotlamhay.vn/", url);
    }
    @ParameterizedTest
    @CsvSource({
            "minhnt17@gmail.com,nhnt1mi0@1234, Nguyễn Tường Minh"
    })
    public void loginTest(String email, String password, String expectedName) {
        driver.get("http://hoctotlamhay.vn/login");
        WebElement emailFiel = driver.findElement(By.id("user_email"));
        WebElement passwordFiel = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.xpath("//button[contains(text(),'Đăng nhập')]"));
        emailFiel.sendKeys(email);
        passwordFiel.sendKeys(password);
        submitButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("https://hoctotlamhay.vn/"));
        WebElement nameElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(text(),'"+ expectedName + "')]")
        ));
        Assertions.assertTrue(nameElement.isDisplayed(), "Không tìm thấy tên: " + expectedName);
    }
    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
