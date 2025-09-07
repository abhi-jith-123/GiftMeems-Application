package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_094 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000);

            // Find all product cards
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No product cards found for ratings/reviews validation.");
            }

            boolean foundProductWithReview = false;
            for (WebElement product : products) {
                // Star rating: check for star icons or appropriate rating element
                List<WebElement> stars = product.findElements(By.xpath(".//*[contains(@class,'star') or contains(@aria-label,'star')]"));
                // Review count: look for element with review count (common: "X reviews" or "X ratings")
                List<WebElement> reviewCounts = product.findElements(By.xpath(".//*[contains(text(),'review') or contains(text(),'Review') or contains(text(),'rating') or contains(text(),'Rating')]"));
                
                if (stars.size() > 0 && reviewCounts.size() > 0) {
                    foundProductWithReview = true;
                    // Optionally: parse/display the counts for further assertions
                    String reviewText = reviewCounts.get(0).getText();
                    if (reviewText.isEmpty() || reviewText.equals("0")) {
                        throw new Exception("Product has stars but missing or zero review count.");
                    }
                }
            }
            if (!foundProductWithReview) {
                throw new Exception("No product with both star rating and review count found.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_094_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
