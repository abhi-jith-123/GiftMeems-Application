package TS_005;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.JavascriptExecutor;

public class TC_067 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://meemees.in/");
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
 // Increased wait time to 20 seconds

            // Scroll to "Best Sellers" section with case-insensitive XPath
            WebElement bestSellersSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'best sellers')]")
                )
            );
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", bestSellersSection);

            // Select product (first product as example)
            WebElement firstBestSeller = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'bestseller')]//button[contains(text(),'Add to Cart')])[1]"))
            );

            // Optionally select quantity if available
            WebElement quantityInput = null;
            try {
                quantityInput = driver.findElement(By.xpath("(//div[contains(@class,'bestseller')]//input[@type='number'])[1]"));
                quantityInput.clear();
                quantityInput.sendKeys("2");
            } catch (Exception e) {
                // Quantity selector not present or not needed
            }

            // Click Add to Cart
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", firstBestSeller);
            firstBestSeller.click();

            // Open the Cart
            WebElement cartIcon = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'cart')] | //button[contains(@aria-label,'Cart')]"))
            );
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", cartIcon);
            cartIcon.click();

            // Validate product name and quantity in the cart
            WebElement cartItemName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='cart-item-name' or @class='product-name']")
            ));
            WebElement cartItemQty = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@class='cart-item-qty' or @name='quantity']")
            ));

            String productName = cartItemName.getText();
            String productQty = cartItemQty.getAttribute("value");

            // Update EXPECTED_PRODUCT to match the actual product name
            String expectedProduct = "EXPECTED_PRODUCT"; // e.g., "Best Seller Product Name"
            String expectedQty = "2";

            if (!productName.contains(expectedProduct) || !productQty.equals(expectedQty)) {
                throw new AssertionError("Cart validation failed! Found: " + productName + " quantity: " + productQty);
            }

            System.out.println("Testcase passed: Selected product with correct quantity appears in cart.");
        } catch (Exception e) {
            try {
                File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(screenshot, new File("BestSellers_AddToCart_Validation_Failed.png"));
                System.out.println("Validation failed. Screenshot captured.");
            } catch (IOException ioe) {
                System.out.println("Failed to capture screenshot. " + ioe.getMessage());
            }
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
