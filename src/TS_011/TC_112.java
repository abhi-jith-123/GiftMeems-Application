package TS_011;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_112 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        // Replace with the expected backend average rating for this scenario
        double expectedAverageRating = 4.5;

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the first product's star rating section (adjust XPath if needed)
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Count full, half, and empty stars (update class names as per your HTML)
            List<WebElement> fullStars = product.findElements(By.xpath(".//*[contains(@class,'star-full')]"));
            List<WebElement> halfStars = product.findElements(By.xpath(".//*[contains(@class,'star-half')]"));
            List<WebElement> emptyStars = product.findElements(By.xpath(".//*[contains(@class,'star-empty')]"));

            // Compute displayed average
            int full = fullStars.size();
            int half = halfStars.size();
            // Typically 5 stars displayed per product
            double displayedAvg = full + half * 0.5;

            // Validation: Should match the expected backend rating (±0.1 to allow for rounding)
            if (Math.abs(displayedAvg - expectedAverageRating) > 0.1) {
                throw new Exception("Displayed star rating (" + displayedAvg + ") does not match backend average rating (" + expectedAverageRating + ").");
            }

            // Optionally, verify that total number of stars is 5
            if (full + half + emptyStars.size() != 5) {
                throw new Exception("Star rating graphic does not show exactly 5 stars.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_112_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
