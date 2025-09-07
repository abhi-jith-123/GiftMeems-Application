package TS_007;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_085 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Get all product cards
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No products found for validation.");
            }

            for (WebElement product : products) {
                // Check for the "BESTSELLER" label
                List<WebElement> bestsellerLabels = product.findElements(By.xpath(".//*[contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'BESTSELLER')]"));
                // If business logic requires only "bestseller" products to have the label:
                // For this sample, if a product claims to be bestseller, the label must be visible.
                if (isProductBestseller(product)) {
                    if (bestsellerLabels.size() == 0 || !bestsellerLabels.get(0).isDisplayed()) {
                        throw new Exception("\"BESTSELLER\" label missing or not visible for a bestseller product.");
                    }
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_085_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    // Placeholder for logic to identify whether the product should have the BESTSELLER label.
    // For this sample, just uses label presence (expand as needed with real data/markup/meta info)
    public static boolean isProductBestseller(WebElement product) {
        List<WebElement> bestsellerLabels = product.findElements(By.xpath(".//*[contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'BESTSELLER')]"));
        return bestsellerLabels.size() > 0;
    }
}
