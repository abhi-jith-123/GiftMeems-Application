package TS_011;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_109 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Find the initial review text (update XPath as needed)
            WebElement reviewTextElem = driver.findElement(By.xpath("(//div[contains(@class,'review-text') or contains(@class,'review__content')])[1]"));
            String initialReviewText = reviewTextElem.getText().trim();

            // Find and click the right arrow in the review section
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'review-next') or contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();
            Thread.sleep(2000); // Allow review to update

            // Get the current review text after navigation
            WebElement changedReviewTextElem = driver.findElement(By.xpath("(//div[contains(@class,'review-text') or contains(@class,'review__content')])[1]"));
            String changedReviewText = changedReviewTextElem.getText().trim();

            // Validation: The current review text should differ from the initial
            if (changedReviewText.equals(initialReviewText)) {
                throw new Exception("Review did not change after clicking next arrow.");
            }

            // Validation: Page URL should remain the same (no reload)
            String urlBefore = driver.getCurrentUrl();
            Thread.sleep(500);
            String urlAfter = driver.getCurrentUrl();
            if (!urlBefore.equals(urlAfter)) {
                throw new Exception("Page URL changed, indicating a page reload: before=" + urlBefore + ", after=" + urlAfter);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_109_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
