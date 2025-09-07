package TS_011;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.regex.*;

public class TC_108 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        // Replace with the actual expected backend count for the test scenario
        int expectedBackendCount = 35;

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the review count element, e.g. 'from 35 reviews'
            WebElement reviewCountElem = driver.findElement(By.xpath("//*[contains(translate(text(),'REVIEWS','reviews'),'review')]"));
            String reviewCountText = reviewCountElem.getText();

            // Extract number from text ("from 35 reviews" or similar)
            Pattern p = Pattern.compile("(\\d+)");
            Matcher m = p.matcher(reviewCountText);
            int displayedCount = -1;
            if (m.find()) {
                displayedCount = Integer.parseInt(m.group(1));
            } else {
                throw new Exception("Failed to extract review count from displayed text: '" + reviewCountText + "'");
            }

            if (displayedCount != expectedBackendCount) {
                throw new Exception("Displayed review count (" + displayedCount + ") does not match backend review count (" + expectedBackendCount + ").");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_108_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
