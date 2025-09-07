package TS_011;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_111 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Find the review count (e.g., “from 35 reviews”) or star rating (choose one that's clickable)
            // Adjust XPath as needed
            WebElement reviewLink = driver.findElement(By.xpath("//*[contains(text(),'review') or contains(@class,'star')]"));
            reviewLink.click();
            Thread.sleep(3000);

            // Validate navigation: URL should contain 'review' or reviews page keyword, or check for reviews list
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            String pageSource = driver.getPageSource().toLowerCase();
            if (!currentUrl.contains("review") && !pageSource.contains("all reviews") && !pageSource.contains("customer reviews")) {
                throw new Exception("Navigation did not lead to the 'all reviews' page. URL: " + currentUrl);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_111_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
