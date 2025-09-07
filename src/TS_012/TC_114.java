package TS_012;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_114 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the email input field for subscription (update XPath if necessary)
            WebElement emailInput = driver.findElement(By.xpath("//input[@type='email']"));
            emailInput.clear();
            emailInput.sendKeys("test@example.com");

            // Locate and click the Subscribe button (update XPath if necessary)
            WebElement subscribeBtn = driver.findElement(By.xpath("//button[contains(.,'Subscribe') or contains(@class,'subscribe')]"));
            subscribeBtn.click();
            Thread.sleep(3000); // Wait for confirmation

            // Verify confirmation message (update XPath or text if necessary)
            WebElement confirmation = driver.findElement(By.xpath("//*[contains(text(),'confirmation') or contains(text(),'Thank') or contains(text(),'successfully subscribed') or contains(text(),'Thank you')]"));
            if (!confirmation.isDisplayed()) {
                throw new Exception("Subscription confirmation message not displayed after entering a valid email.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_114_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
