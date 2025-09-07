package TS_009;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_101 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let product list load

            // Find all product cards
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No product cards found on product list.");
            }

            for (WebElement product : products) {
                // Locate the price element
                WebElement price = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
                String priceText = price.getText().trim();

                // Validation: Must include "Rs." and a number
                if (!priceText.startsWith("Rs.") && !priceText.startsWith("₹")) {
                    throw new Exception("Price format incorrect: missing 'Rs.' or '₹' for price '" + priceText + "'");
                }
                // Must also contain a valid number after Rs./₹
                String amount = priceText.replaceAll("[^0-9]", "");
                if (amount.isEmpty()) {
                    throw new Exception("Price format incorrect: no numeric value in '" + priceText + "'");
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_101_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
