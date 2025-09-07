package TS_012;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_113 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the email input (update XPath to target your subscription section)
            WebElement emailInput = driver.findElement(By.xpath("//input[@type='email']"));

            if (!emailInput.isDisplayed()) {
                throw new Exception("Email input box is not visible.");
            }

            String placeholder = emailInput.getAttribute("placeholder").trim();
            if (!placeholder.equals("Your email goes here.")) {
                throw new Exception("Email input box placeholder is incorrect. Found: '" + placeholder + "'");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_113_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
