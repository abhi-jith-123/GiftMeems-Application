package TS_002;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;

public class TC_007 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Open the MeeMee's homepage
            driver.get("https://meemees.in/");

            // Find the MeeMee's logo in the header
            WebElement logo = driver.findElement(By.xpath("//a[contains(@class,'site-logo')]/img[contains(@alt,\"Meemee's\")]"));

            if (!logo.isDisplayed()) {
                throw new Exception("MeeMee's logo is not displayed.");
            }

            System.out.println("Testcase passed: MeeMee's logo is displayed.");
        } catch (Exception e) {
            System.out.println("Testcase failed: " + e.getMessage());
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);
                FileHandler.copy(source, new File("meemees_logo_failure.png"));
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
