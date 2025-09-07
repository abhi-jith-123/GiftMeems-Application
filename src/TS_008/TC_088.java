package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_088 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Locate first product card
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));

            // Locate the size dropdown in the product card (update XPath if needed)
            WebElement sizeDropdown = product.findElement(By.xpath(".//select[contains(@class,'size') or contains(@name,'size')]"));

            // Select "100ml"
            Select select = new Select(sizeDropdown);
            select.selectByVisibleText("100ml");
            Thread.sleep(1500);

            // Get price for 100ml
            WebElement priceElement = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
            String price100Text = priceElement.getText().replaceAll("[^0-9.]", "");
            double price100 = Double.parseDouble(price100Text);

            // Select "500ml"
            select.selectByVisibleText("500ml");
            Thread.sleep(1500);

            // Get price for 500ml
            String price500Text = priceElement.getText().replaceAll("[^0-9.]", "");
            double price500 = Double.parseDouble(price500Text);

            // Validation: The prices should not be the same
            if (price100 == price500) {
                throw new Exception("Price did not update when changing size from 100ml to 500ml! 100ml: " + price100 + " , 500ml: " + price500);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            // Screenshot on failure
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_088_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
