package TS_009;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_095 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            // Open the bestseller ice cream cakes page (modify URL if needed)
            driver.get("https://meemees.in/collections/bestseller-ice-cream-cakes");
            Thread.sleep(4000);

            // Locate all product cards on the page
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No products found on the bestseller ice cream cakes page.");
            }

            for (WebElement product : products) {
                // Name
                WebElement name = product.findElement(By.xpath(".//*[contains(@class,'product-block__title')]"));
                String productName = name.getText().trim();
                if (productName.isEmpty()) {
                    throw new Exception("Product name is missing!");
                }

                // Image
                WebElement img = product.findElement(By.xpath(".//img"));
                String imgSrc = img.getAttribute("src");
                if (imgSrc == null || imgSrc.trim().isEmpty()) {
                    throw new Exception("Product image is missing!");
                }

                // Price
                WebElement price = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
                String priceText = price.getText().trim();
                if (priceText.isEmpty()) {
                    throw new Exception("Product price is missing!");
                }

                // Quantity selector: usually <select> or <input type='number'>
                List<WebElement> qtySelector = product.findElements(By.xpath(".//select[contains(@class,'quantity') or contains(@name,'quantity')] | .//input[@type='number']"));
                if (qtySelector.size() == 0) {
                    throw new Exception("Quantity selector is missing!");
                }

                // Reviews: look for a rating or review count
                List<WebElement> reviewStars = product.findElements(By.xpath(".//*[contains(@class,'star') or contains(@aria-label,'star')]"));
                List<WebElement> reviewCounts = product.findElements(By.xpath(".//*[contains(text(),'review') or contains(text(),'Review') or contains(text(),'rating') or contains(text(),'Rating')]"));
                if (reviewStars.size() == 0 && reviewCounts.size() == 0) {
                    System.out.println("Warning: No rating/review info for product '" + productName + "'");
                }

                // Add to Cart button
                WebElement addToCart = product.findElement(By.xpath(".//span[@data-add-to-cart-text] | .//button[contains(.,'Add to Cart')]"));
                if (!addToCart.isDisplayed()) {
                    throw new Exception("\"Add to Cart\" button not visible for product: " + productName);
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_095_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
