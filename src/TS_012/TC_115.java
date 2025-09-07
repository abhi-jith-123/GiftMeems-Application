package TS_012;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_115 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Locate the email field and enter invalid email (no "@")
            WebElement emailInput = driver.findElement(By.xpath("//input[@type='email']"));
            emailInput.clear();
            emailInput.sendKeys("testexample.com");

            // Locate and click the subscribe button
            WebElement subscribeBtn = driver.findElement(By.xpath("//button[contains(.,'Subscribe') or contains(@class,'subscribe')]"));
            subscribeBtn.click();
            Thread.sleep(2000); // Wait for error message

            // Locate the error message
            WebElement errorMsg = driver.findElement(By.xpath("//*[contains(text(),'Please enter a valid email address')]"));
            if (!errorMsg.isDisplayed()) {
                throw new Exception("Error message not displayed for invalid email.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_115_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
