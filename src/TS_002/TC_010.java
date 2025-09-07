package TS_002;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
public class TC_010 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://meemees.in/");

            // Find and click the cart icon in the header
            WebElement cartIcon = driver.findElement(By.xpath("//a[@id='cart-icon-bubble']"));
            cartIcon.click();

            // Wait for URL to contain 'cart' (MeeMee's cart page is usually /cart)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            boolean redirected = wait.until(ExpectedConditions.urlContains("cart"));

            if (!redirected) {
                throw new Exception("Did not redirect to the cart page after clicking cart icon.");
            }

            System.out.println("Testcase passed: Redirected to cart page after clicking cart icon.");
        } catch (Exception e) {
            System.out.println("Testcase failed: " + e.getMessage());
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);
                FileHandler.copy(source, new File("cart_icon_redirect_failure.png"));
                System.out.println("Screenshot taken for failure.");
            } catch (Exception ex) {
                System.out.println("Failed to capture screenshot: " + ex.getMessage());
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}