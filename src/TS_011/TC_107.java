package TS_011;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_107 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // 1. Check heading
            WebElement heading = driver.findElement(By.xpath("//*[contains(text(),'Let customers speak for us')]"));
            if (!heading.isDisplayed())
                throw new Exception("Review section heading 'Let customers speak for us' is not visible.");

            // 2. Verify presence of at least one rating (star), and review count
            List<WebElement> ratingStars = driver.findElements(By.xpath("//*[contains(@class,'star') or contains(@aria-label,'star')]"));
            if (ratingStars.size() == 0)
                throw new Exception("No rating stars found in review section.");

            WebElement reviewCount = driver.findElement(By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'review')]"));
            String reviewCountText = reviewCount.getText().trim();
            if (reviewCountText.isEmpty() || reviewCountText.equals("0"))
                throw new Exception("Review count is missing or zero.");

            // 3. Verify presence of at least one review text and reviewer name
            WebElement reviewText = driver.findElement(By.xpath("//*[contains(@class,'review-text') or contains(@class,'review__content')]"));
            if (!reviewText.isDisplayed() || reviewText.getText().trim().isEmpty())
                throw new Exception("Review text is not visible.");

            WebElement reviewerName = driver.findElement(By.xpath("//*[contains(@class,'review-author') or contains(@class,'review__author')]"));
            if (!reviewerName.isDisplayed() || reviewerName.getText().trim().isEmpty())
                throw new Exception("Reviewer name is not visible.");

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_107_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
