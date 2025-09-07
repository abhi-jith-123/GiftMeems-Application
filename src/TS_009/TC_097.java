package TS_009;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_097 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000);

            // Select the first product card
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Select desired quantity (try 2; adjust XPath/select strategy as appropriate)
            WebElement qtySelector = product.findElement(By.xpath(".//select[contains(@class,'quantity') or contains(@name,'quantity')]"));
            Select qtySelect = new Select(qtySelector);
            qtySelect.selectByVisibleText("2");
            Thread.sleep(1500);

            // Get product name and price before adding to cart
            String productName = product.findElement(By.xpath(".//*[contains(@class,'product-block__title')]")).getText().trim();
            String productPriceText = product.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText().replaceAll("[^0-9.]", "");
            double unitPrice = Double.parseDouble(productPriceText);

            // Click Add to Cart
            WebElement addToCart = product.findElement(By.xpath(".//span[@data-add-to-cart-text]"));
            addToCart.click();
            Thread.sleep(3000);

            // Go to cart page
            WebElement cartBtn = driver.findElement(By.xpath("//a[contains(@href,'cart') or contains(@aria-label,'cart')]"));
            cartBtn.click();
            Thread.sleep(3000);

            // Get details in cart
            WebElement cartItem = driver.findElement(By.xpath("//div[contains(@class,'cart-item')]"));
            String cartProductName = cartItem.findElement(By.xpath(".//*[contains(@class,'product-block__title')]")).getText().trim();
            String cartProductPriceText = cartItem.findElement(By.xpath(".//*[contains(@class,'product-price')]")).getText().replaceAll("[^0-9.]", "");
            String cartQuantity = cartItem.findElement(By.xpath(".//input[@type='number' or contains(@class,'quantity')]")).getAttribute("value").trim();

            // Validate name, quantity, and final price
            if (!cartProductName.equals(productName)) {
                throw new Exception("Product name mismatch. Expected: " + productName + ", Found: " + cartProductName);
            }
            if (!cartQuantity.equals("2")) {
                throw new Exception("Product quantity mismatch. Expected: 2, Found: " + cartQuantity);
            }
            double cartPrice = Double.parseDouble(cartProductPriceText);
            if (cartPrice != unitPrice * 2) {
                throw new Exception("Cart price mismatch. Expected: " + (unitPrice * 2) + ", Found: " + cartPrice);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_097_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
