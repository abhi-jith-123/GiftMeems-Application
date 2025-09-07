package TS_006;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_073 {
	
		 public static void main(String[] args) {
		        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        try {
		            driver.get("https://meemees.in/");
		            Thread.sleep(4000); // Wait for page to load

		            // Locate all product cards using XPath
		            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));

		            if (products.size() == 0) {
		                throw new Exception("No products found on the listing page");
		            }

		            for (WebElement product : products) {
		                // Image validation using XPath
		                WebElement img = product.findElement(By.xpath(".//img"));
		                String imgSrc = img.getAttribute("src");
		                if (imgSrc == null || imgSrc.trim().isEmpty()) {
		                    throw new Exception("Product image is missing");
		                }

		                // Name validation using XPath
		                WebElement name = product.findElement(By.xpath(".//*[contains(@class,'product-title')]"));
		                String productName = name.getText();
		                if (productName.trim().isEmpty()) {
		                    throw new Exception("Product name is missing");
		                }

		                // Price validation using XPath
		                WebElement price = product.findElement(By.xpath(".//*[contains(@class,'product-price')]"));
		                String productPrice = price.getText();
		                if (productPrice.trim().isEmpty()) {
		                    throw new Exception("Product price is missing");
		                }

		                // Add to Cart button validation using XPath (case-insensitive)
		                WebElement addToCart = product.findElement(By.xpath(".//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add to cart')]"));
		                if (!addToCart.isDisplayed()) {
		                    throw new Exception("\"Add to Cart\" button is not visible for a product");
		                }
		            }
		            System.out.println("testcase passed");
		        } catch (Exception e) {
		            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		            try {
		                FileHandler.copy(scrFile, new File("product_listing_testcase_failure.png"));
		            } catch (IOException ioe) {
		                System.out.println("Screenshot capture failed: " + ioe.getMessage());
		            }
		            System.out.println("Testcase failed: " + e.getMessage());
		        } finally {
		            driver.quit();
		        }
		    }
		}
