package TS_012;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_119 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the email input and enter invalid email with special character
            WebElement emailInput = driver.findElement(By.xpath("//input[@type='email']"));
            emailInput.clear();
            emailInput.sendKeys("test@exa!mple.com");

            // Locate and click the Subscribe button
            WebElement subscribeBtn = driver.findElement(By.xpath("//button[contains(.,'Subscribe') or contains(@class,'subscribe')]"));
            subscribeBtn.click();
            Thread.sleep(2000); // Wait for error message

            // Check for invalid email error message
            WebElement errorMsg = driver.findElement(By.xpath("//*[contains(text(),'invalid email') or contains(text(),'valid email')]"));
            if (!errorMsg.isDisplayed()) {
                throw new Exception("Error message not displayed for email with invalid special characters.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_119_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
