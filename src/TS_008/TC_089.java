package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_089 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for product carousel to load

            // Select first product card
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Select a product size (e.g., "500ml"). Adjust if your dropdown uses different values.
            WebElement sizeDropdown = product.findElement(By.xpath(".//select[contains(@class,'size') or contains(@name,'size')]"));
            Select select = new Select(sizeDropdown);
            select.selectByVisibleText("500ml");
            Thread.sleep(1500);

            // Get product name and price before adding to cart
            String productName = product.findElement(By.xpath(".//*[contains(@class,'product-block__title')]")).getText().trim();
            String selectedSize = select.getFirstSelectedOption().getText().trim();
            String productPrice = product.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText().replaceAll("[^0-9.]", "");

            // Click "Add to Cart" button
            WebElement addToCart = product.findElement(By.xpath(".//span[@data-add-to-cart-text]"));
            addToCart.click();
            Thread.sleep(3000);

            // Open cart (update XPath if cart link differs)
            WebElement cartBtn = driver.findElement(By.xpath("//a[contains(@href,'cart') or contains(@aria-label,'cart')]"));
            cartBtn.click();
            Thread.sleep(3000);

            // Get product details from cart (adjust XPath if structure differs)
            WebElement cartItem = driver.findElement(By.xpath("//div[contains(@class,'cart-item')]"));
            String cartProductName = cartItem.findElement(By.xpath(".//*[contains(@class,'product-block__title')]")).getText().trim();
            String cartProductPrice = cartItem.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText().replaceAll("[^0-9.]", "");
            String cartProductSize = cartItem.findElement(By.xpath(".//*[contains(text(),'ml')]")).getText().trim();

            // Validations
            if (!cartProductName.equals(productName)) {
                throw new Exception("Product name does not match: expected='" + productName + "', cart='" + cartProductName + "'");
            }
            if (!cartProductPrice.equals(productPrice)) {
                throw new Exception("Product price does not match: expected='" + productPrice + "', cart='" + cartProductPrice + "'");
            }
            if (!cartProductSize.equals(selectedSize)) {
                throw new Exception("Product size does not match: expected='" + selectedSize + "', cart='" + cartProductSize + "'");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_089_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
