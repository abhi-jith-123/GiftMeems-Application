package TS_012;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_118 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the email input and enter a valid email
            WebElement emailInput = driver.findElement(By.xpath("//input[@type='email']"));
            emailInput.clear();
            emailInput.sendKeys("test@example.com");

            // Locate and click the Subscribe button
            WebElement subscribeBtn = driver.findElement(By.xpath("//button[contains(.,'Subscribe') or contains(@class,'subscribe')]"));
            subscribeBtn.click();
            Thread.sleep(3000); // Wait for response

            // Locate confirmation/success message
            WebElement confirmation = driver.findElement(By.xpath("//*[contains(text(),'success') or contains(text(),'Thank you') or contains(text(),'subscribed') or contains(text(),'confirmation')]"));
            if (!confirmation.isDisplayed()) {
                throw new Exception("Confirmation or success message not displayed after subscribing with valid email.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_118_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
