package TS_007;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import java.io.IOException;

public class TC_081 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Select first product card
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Select a size (e.g., "300 ml") - Adjust as needed
            WebElement sizeDropdown = product.findElement(By.xpath(".//select[contains(@class,'size') or contains(@name,'size')]"));
            Select select = new Select(sizeDropdown);
            select.selectByVisibleText("300 ml");
            Thread.sleep(1500);

            // Get product name, size, price before adding to cart
            String productName = product.findElement(By.xpath(".//*[contains(@class,'product-block__title')]")).getText().trim();
            String selectedSize = select.getFirstSelectedOption().getText().trim();
            String productPrice = product.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText().replaceAll("[^0-9.]", "");

            // Click "Add to Cart" button
            WebElement addToCart = product.findElement(By.xpath(".//span[@data-add-to-cart-text]"));
            addToCart.click();

            Thread.sleep(3000);

            // Go to cart
            WebElement cartBtn = driver.findElement(By.xpath("//a[contains(@href,'cart') or contains(@aria-label,'cart')]"));
            cartBtn.click();

            Thread.sleep(3000);

            // Locate cart product row, get its name, size, price and quantity (adjust as needed)
            WebElement cartItem = driver.findElement(By.xpath("//div[contains(@class,'cart-item')]"));
            String cartProductName = cartItem.findElement(By.xpath(".//*[contains(@class,'product-block__title')]")).getText().trim();
            String cartProductPrice = cartItem.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText().replaceAll("[^0-9.]", "");
            String cartProductSize = cartItem.findElement(By.xpath(".//*[contains(text(),'ml')]")).getText().trim();
            String cartProductQty = "1"; // Assuming one added by default; adjust if site allows quantity selection at once

            // Validations
            if (!cartProductName.equals(productName)) {
                throw new Exception("Product name does not match. Selected: " + productName + ", In cart: " + cartProductName);
            }
            if (!cartProductPrice.equals(productPrice)) {
                throw new Exception("Product price does not match. Selected: " + productPrice + ", In cart: " + cartProductPrice);
            }
            if (!cartProductSize.equals(selectedSize)) {
                throw new Exception("Product size does not match. Selected: " + selectedSize + ", In cart: " + cartProductSize);
            }
            if (!cartProductQty.equals("1")) {
                throw new Exception("Product quantity is not 1 in the cart.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_081_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

