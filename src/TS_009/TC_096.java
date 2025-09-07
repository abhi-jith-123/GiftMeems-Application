package TS_009;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_096 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate first product card
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Locate the quantity dropdown in the product card
            WebElement qtyDropdown = product.findElement(By.xpath(".//select[contains(@class,'quantity') or contains(@name,'quantity')]"));
            Select select = new Select(qtyDropdown);

            // Select "½ kg" (may be written as "0.5 kg", "Half kg", etc — adjust as per your site's text)
            select.selectByVisibleText("½ kg");
            Thread.sleep(1500);

            // Get price for ½ kg
            WebElement priceElement = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
            String priceHalfText = priceElement.getText().replaceAll("[^0-9.]", "");
            double priceHalf = Double.parseDouble(priceHalfText);

            // Select "1 kg"
            select.selectByVisibleText("1 kg");
            Thread.sleep(1500);

            // Get price for 1 kg
            String priceOneKgText = priceElement.getText().replaceAll("[^0-9.]", "");
            double priceOneKg = Double.parseDouble(priceOneKgText);

            // Validation: Prices should differ for different quantities
            if (priceHalf == priceOneKg) {
                throw new Exception("Price did not update when changing quantity from ½ kg to 1 kg! Both prices: " + priceOneKg);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_096_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

