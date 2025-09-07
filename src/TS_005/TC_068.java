package TS_005;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;
import java.util.List;


public class TC_068 {

	
		 public static void main(String[] args) {
		        WebDriver driver = null;
		        try {
		            // Setup WebDriver
	            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
		            driver = new ChromeDriver();
		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		            driver.get("https://meemees.in/"); // <-- Replace with actual URL

		            // Use XPath to find all product elements
		            List<WebElement> products = driver.findElements(By.xpath("//div[@class='product-block__rating theme-product-reviews-summary']"));


		            boolean allValid = true;
		            for (WebElement product : products) {
		                // XPath for star rating and review count (update as per actual HTML)
		            	WebElement starRating = product.findElement(By.xpath(".//span[contains(@class, 'cc-rating-stars--active')]"));
		            	WebElement reviewCount = product.findElement(By.xpath("//span[contains(@class, 'cc-rating-custom-caption')]"));

		                if (!starRating.isDisplayed()) {
		                    allValid = false;
		                    throw new Exception("Star rating not displayed for product");
		                }
		                if (!reviewCount.isDisplayed()) {
		                    allValid = false;
		                    throw new Exception("Review count not displayed for product");
		                }
		            }

		            if (allValid) {
		                System.out.println("Testcase passed: Star rating and review count are displayed for all products.");
		            }
		        } catch (Exception e) {
		            System.out.println("Testcase failed: " + e.getMessage());
		            try {
		                TakesScreenshot ts = (TakesScreenshot) driver;
		                File source = ts.getScreenshotAs(OutputType.FILE);
		                FileHandler.copy(source, new File("screenshot.png"));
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
//
//
