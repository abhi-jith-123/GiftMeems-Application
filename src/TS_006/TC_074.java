package TS_006;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_074 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Locate the first product card
            WebElement product = driver.findElement(By.xpath("(//div[@class='detailsWrap']"));

            // Get product name and price before adding to cart
            String productName = product.findElement(By.xpath(".//*[contains(@class,'product-title')]")).getText();
            String productPrice = product.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText();

            // Click "Add to Cart" button inside the product card
            WebElement addToCart = product.findElement(By.xpath(".//div[contains(@class,'loading__spinner') and contains(@class,'hidden')]"));
            addToCart.click();

            Thread.sleep(3000); // Wait for the product to be added

            // Go to cart (Update XPath for cart link/button if needed)
            WebElement cartBtn = driver.findElement(By.xpath("//a[contains(@href,'cart') or contains(@aria-label, 'cart')]"));
            cartBtn.click();

            Thread.sleep(3000); // Wait for cart page to load

            // Locate product entry in cart (Update XPath as per the cart table/structure)
            WebElement cartProductName = driver.findElement(By.xpath("//div[contains(@class,'cart')]//div[contains(@class,'cart-item')]//*[contains(@class,'product-title')]"));
            WebElement cartProductPrice = driver.findElement(By.xpath("//div[contains(@class,'cart')]//div[contains(@class,'cart-item')]//*[contains(@class,'product-price')]"));
            WebElement cartProductQuantity = driver.findElement(By.xpath("//div[contains(@class,'cart')]//div[contains(@class,'cart-item')]//*[contains(@class,'quantity')]"));

            // Validate name, price, and quantity (assumed to be 1 after 1 click)
            if (!cartProductName.getText().equals(productName)) {
                throw new Exception("Product name in cart does not match");
            }
            if (!cartProductPrice.getText().equals(productPrice)) {
                throw new Exception("Product price in cart does not match");
            }
            if (!cartProductQuantity.getText().equals("1")) {
                throw new Exception("Product quantity in cart is not 1");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            // Take screenshot if validation fails
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_074_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
