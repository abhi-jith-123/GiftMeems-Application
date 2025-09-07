package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_093 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Find all product card elements
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No product cards found for validation.");
            }

            for (WebElement product : products) {
                // Look for a BESTSELLER label inside each card (case-insensitive)
                List<WebElement> bestsellerLabels = product.findElements(By.xpath(".//*[contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'BESTSELLER')]"));

                // Insert actual business logic here:
                // For demonstration: If label exists, it must be visible. If no label, that's okay.
                for (WebElement label : bestsellerLabels) {
                    if (!label.isDisplayed()) {
                        throw new Exception("BESTSELLER label is present but not visible for a card.");
                    }
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_093_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
