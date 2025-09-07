package TS_007;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import java.io.IOException;

public class TC_080 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Locate first product card
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Locate the size dropdown within the product card (update xpath as needed)
            WebElement sizeDropdown = product.findElement(By.xpath(".//select[contains(@class,'size') or contains(@name,'size')]"));

            // Select "125 ml"
            Select select = new Select(sizeDropdown);
            select.selectByVisibleText("125 ml");
            Thread.sleep(2000);

            // Get price for 125 ml
            WebElement priceElement = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
            String price125Text = priceElement.getText().replaceAll("[^0-9.]", "");
            double price125 = Double.parseDouble(price125Text);

            // Select "300 ml"
            select.selectByVisibleText("300 ml");
            Thread.sleep(2000);

            // Get price for 300 ml
            String price300Text = priceElement.getText().replaceAll("[^0-9.]", "");
            double price300 = Double.parseDouble(price300Text);

            // Validation: Price must update for different sizes
            if (price125 == price300) {
                throw new Exception("Price did not update when selecting different sizes! 125 ml: " + price125 + " , 300 ml: " + price300);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_080_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
