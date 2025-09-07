package TS_009;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_098 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for product list

            // Get all product cards
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No product cards found for review stars display check.");
            }

            boolean foundAtLeastOne = false;
            for (WebElement product : products) {
                // Review stars (look for elements with 'star' in class or aria-label)
                List<WebElement> stars = product.findElements(By.xpath(".//*[contains(@class,'star') or contains(@aria-label,'star')]"));
                // Review count (look for element containing 'review' or 'reviews')
                List<WebElement> reviewCounts = product.findElements(By.xpath(".//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'review')]"));

                // Both stars and review count should be present for a "reviewed" product
                if (stars.size() > 0 && reviewCounts.size() > 0) {
                    foundAtLeastOne = true;
                    String reviewText = reviewCounts.get(0).getText().trim();
                    if (reviewText.isEmpty() || reviewText.equals("0")) {
                        throw new Exception("Product has review stars but no review count or shows zero.");
                    }
                }
            }
            if (!foundAtLeastOne) {
                throw new Exception("No product with both review stars and review count found.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_098_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
