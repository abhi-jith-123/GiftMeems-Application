package TS_005;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TC_064 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            // Setup WebDriver (make sure chromedriver path is set correctly)
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            driver.manage().window().maximize();

            // 1. Go to product list
            driver.get("https://meemees.in/");

            // 2. Wait explicitly for "Box of 4" button and click it
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // 10 seconds timeout
            WebElement boxOf4 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Box of 4')]")));
            boxOf4.click();

            // Additional steps could go here

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
