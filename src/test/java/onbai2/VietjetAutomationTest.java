import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class VietjetAutomationTest {

    @Test
    public void testDangKyTaiKhoan() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            driver.manage().window().maximize();
            driver.get("https://www.vietjetair.com/vi/signup");
            System.out.println("✅ Đã mở trang đăng ký Vietjet.");

            // Chờ trang tải xong
            Thread.sleep(4000);

            // Nếu mở tab mới -> chuyển sang tab đó
            String currentWindow = driver.getWindowHandle();
            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                if (!window.equals(currentWindow)) {
                    driver.switchTo().window(window);
                    System.out.println("🔄 Đã chuyển sang tab mới: " + driver.getTitle());
                }
            }

            // Cuộn xuống để hiển thị form
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 400);");

            // Chờ form hiện ra — dùng input name/email thay vì <form>
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@type,'email')]")
            ));

            // Điền thông tin
            emailInput.sendKeys("testvietjet" + System.currentTimeMillis() + "@gmail.com");
            driver.findElement(By.xpath("//input[contains(@type,'password')]")).sendKeys("Test12345@");
            driver.findElement(By.xpath("//input[contains(@type,'text') or contains(@name,'firstName')]")).sendKeys("Huong");

            System.out.println("✅ Đã nhập thông tin cơ bản vào form.");

            // Click nút đăng ký (tùy theo text hoặc class)
            try {
                WebElement submitBtn = driver.findElement(By.xpath("//button[contains(text(),'Đăng ký') or contains(text(),'Register')]"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
                System.out.println("✅ Đã nhấn nút 'Đăng ký'.");
            } catch (Exception e) {
                System.out.println("⚠️ Không tìm thấy nút 'Đăng ký'. Có thể trang đổi cấu trúc.");
            }

            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("🔚 Đã đóng trình duyệt.");
        }
    }
}
