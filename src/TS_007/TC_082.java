package TS_007;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_082 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Add first product to cart
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));
            WebElement addToCart = product.findElement(By.xpath(".//span[@data-add-to-cart-text]"));
            addToCart.click();

            Thread.sleep(3000);

            // Go to cart (update xpath as needed)
            WebElement cartBtn = driver.findElement(By.xpath("//a[contains(@href,'cart') or contains(@aria-label,'cart')]"));
            cartBtn.click();

            Thread.sleep(3000);

            // Get product unit price in cart
            WebElement priceElement = driver.findElement(By.xpath("//div[contains(@class,'cart-item')]//div[contains(@class,'product-price')]"));
            String priceText = priceElement.getText().replaceAll("[^0-9.]", "");
            double unitPrice = Double.parseDouble(priceText);

            // Get total price (before quantity change)
            WebElement totalPriceElement = driver.findElement(By.xpath("//div[contains(@class,'cart-total')]//span"));
            String totalPriceText = totalPriceElement.getText().replaceAll("[^0-9.]", "");
            double totalPriceBefore = Double.parseDouble(totalPriceText);

            // Increase quantity (update xpath for increase button)
            WebElement increaseBtn = driver.findElement(By.xpath("//button[contains(@class,'increase') or text() = '+']"));
            increaseBtn.click();

            Thread.sleep(2000);

            // Get updated total price after increasing quantity
            String totalPriceTextAfter = totalPriceElement.getText().replaceAll("[^0-9.]", "");
            double totalPriceAfter = Double.parseDouble(totalPriceTextAfter);

            if (totalPriceAfter != unitPrice * 2) {
                throw new Exception("Total price did not update correctly after increasing quantity. Expected: " 
                        + (unitPrice * 2) + ", Found: " + totalPriceAfter);
            }

            // Decrease quantity back to 1 (update xpath for decrease button)
            WebElement decreaseBtn = driver.findElement(By.xpath("//button[contains(@class,'decrease') or text() = '-']"));
            decreaseBtn.click();

            Thread.sleep(2000);

            // Get total price after decreasing quantity
            String totalPriceTextFinal = totalPriceElement.getText().replaceAll("[^0-9.]", "");
            double totalPriceFinal = Double.parseDouble(totalPriceTextFinal);

            if (totalPriceFinal != unitPrice) {
                throw new Exception("Total price did not update correctly after decreasing quantity. Expected: " 
                        + unitPrice + ", Found: " + totalPriceFinal);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_082_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}


            