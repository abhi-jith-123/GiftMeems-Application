package TS_011;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_110 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Find the initial review text (update XPath as needed)
            WebElement reviewTextElem = driver.findElement(By.xpath("(//div[contains(@class,'review-text') or contains(@class,'review__content')])[1]"));
            String initialReviewText = reviewTextElem.getText().trim();

            // Click the right arrow to go forward first, to ensure there is a previous review to navigate to.
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'review-next') or contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();
            Thread.sleep(2000);

            // Now get the just-navigated-to review
            WebElement afterRightReviewElem = driver.findElement(By.xpath("(//div[contains(@class,'review-text') or contains(@class,'review__content')])[1]"));
            String afterRightReviewText = afterRightReviewElem.getText().trim();

            // Click the left arrow (previous)
            WebElement leftArrow = driver.findElement(By.xpath("//button[contains(@class,'review-prev') or contains(@class,'left-arrow') or @aria-label='Previous']"));
            leftArrow.click();
            Thread.sleep(2000);

            // Get the review text after clicking previous
            WebElement afterLeftReviewElem = driver.findElement(By.xpath("(//div[contains(@class,'review-text') or contains(@class,'review__content')])[1]"));
            String afterLeftReviewText = afterLeftReviewElem.getText().trim();

            // Validation: The review after left click should match the original (first)
            if (!afterLeftReviewText.equals(initialReviewText)) {
                throw new Exception("Previous review is not displayed after clicking left arrow.");
            }

            // Ensure there was an actual review change for the navigation step
            if (afterRightReviewText.equals(initialReviewText)) {
                throw new Exception("Right arrow did not change to a new review, cannot test previous navigation.");
            }

            // Validation: No page reload (compare URLs)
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
                FileHandler.copy(scrFile, new File("TC_110_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
