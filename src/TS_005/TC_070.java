package TS_005;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;
import java.util.List;
public class TC_070 {

	
		 public static void main(String[] args) {
		        WebDriver driver = null;
		        try {
		            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
		            driver = new ChromeDriver();
		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		            driver.get("https://meemees.in/");
		            // Each product block (update this XPath to your actual product selector if needed)
		            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-block')]"));

		            for (WebElement product : products) {
		                // Bestseller tag: <span class="product-label cs-custom-badge">BESTSELLER</span>
		                WebElement bestsellerTag = product.findElement(By.xpath(".//span[contains(@class,'cs-custom-badge') and text()='BESTSELLER']"));
		                if (!bestsellerTag.isDisplayed()) {
		                    throw new Exception("\"Bestseller\" tag not visible for a product.");
		                }
		            }
		            System.out.println("Testcase passed: Bestseller tag is visible for each product.");
		        } catch (Exception e) {
		            System.out.println("Testcase failed: " + e.getMessage());
		            try {
		                TakesScreenshot ts = (TakesScreenshot) driver;
		                File source = ts.getScreenshotAs(OutputType.FILE);
		                FileHandler.copy(source, new File("bestseller_tag_failure.png"));
		                System.out.println("Screenshot taken for failure.");
		            } catch (Exception ex) {
		                System.out.println("Failed to capture screenshot: " + ex.getMessage());
		            }
		        } finally {
		            if (driver != null) {
		                driver.quit();
		            }
		        }
		    }
		}


