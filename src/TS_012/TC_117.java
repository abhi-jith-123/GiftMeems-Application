package TS_012;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_117 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the email field and ensure it is empty
            WebElement emailInput = driver.findElement(By.xpath("//input[@type='email']"));
            emailInput.clear();

            // Locate and click the Subscribe button
            WebElement subscribeBtn = driver.findElement(By.xpath("//button[contains(.,'Subscribe') or contains(@class,'subscribe')]"));
            subscribeBtn.click();
            Thread.sleep(2000); // Wait for error message

            // Locate the error message
            WebElement errorMsg = driver.findElement(By.xpath("//*[contains(text(),'Email is required')]"));
            if (!errorMsg.isDisplayed()) {
                throw new Exception("Error message 'Email is required.' not displayed for empty email field.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_117_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
