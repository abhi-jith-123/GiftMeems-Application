package TS_005;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class TC_069 {

	

		public static void main(String[] args) {
	        WebDriver driver = null;
	        try {
	            // Setup ChromeDriver (ensure the chromedriver path is correct)
	            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
	            driver = new ChromeDriver();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	            // Go to the main product listing page (replace with your URL)
	            driver.get("https://meemees.in/");

	            // Find all product containers (adjust XPath if product class name differs)
	            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-item')]"));

	            for (WebElement product : products) {
	                // Locate the price element within each product (adjust XPath as needed)
	                WebElement price = product.findElement(By.xpath(".//*[contains(@class,'price')]"));
	                if (!price.isDisplayed()) {
	                    throw new Exception("Price not displayed for a product.");
	                }
	            }
	            System.out.println("Testcase passed: Price is displayed for each product.");
	        } catch (Exception e) {
	            System.out.println("Testcase failed: " + e.getMessage());
	            try {
	                TakesScreenshot ts = (TakesScreenshot) driver;
	                File source = ts.getScreenshotAs(OutputType.FILE);
	                FileHandler.copy(source, new File("price_display_failure.png"));
	                System.out.println("Screenshot taken for failure.");
	            } catch (Exception ex) {
	                System.out.println("Failed to capture screenshot: " + ex.getMessage());
	            }
	        } finally {
	            // Close browser in all cases
	            if (driver != null) {
	                driver.quit();
	            }
	        }
	    }
	

	}


