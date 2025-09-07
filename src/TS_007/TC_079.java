package TS_007;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_079 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Locate all product cards
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No products found for validation.");
            }

            for (WebElement product : products) {
                // Image validation
                WebElement img = product.findElement(By.xpath(".//img"));
                String imgSrc = img.getAttribute("src");
                if (imgSrc == null || imgSrc.trim().isEmpty()) {
                    throw new Exception("Product image is missing!");
                }

                // Name validation
                WebElement name = product.findElement(By.xpath(".//*[contains(@class,'product-block__title')]"));
                String productName = name.getText();
                if (productName.trim().isEmpty()) {
                    throw new Exception("Product name is missing!");
                }

                // Size options validation (if size options exist)
                List<WebElement> sizes = product.findElements(By.xpath(".//select[contains(@class,'size') or contains(@name,'size')] | .//*[contains(text(),'Size')]"));
                if (sizes.size() == 0) {
                    System.out.println("Warning: Product has no explicit size options.");
                    // throw new Exception("Product size option is missing!"); // Uncomment if required
                }

                // Price validation
                WebElement price = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
                String productPrice = price.getText();
                if (productPrice.trim().isEmpty()) {
                    throw new Exception("Product price is missing!");
                }

                // Add to Cart button validation
                WebElement addToCart = product.findElement(By.xpath(".//span[@data-add-to-cart-text] | .//button[contains(.,'Add to Cart')]"));
                if (!addToCart.isDisplayed()) {
                    throw new Exception("\"Add to Cart\" button is not visible!");
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_079_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
