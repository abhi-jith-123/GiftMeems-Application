package TS_005;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class TC_062 {

	
		
		 
			 public static void main(String[] args) {
			        WebDriver driver = new ChromeDriver();

			        try {
			            driver.get("https://meemees.in/"); // Replace with actual URL

			            // Use explicit wait for the section visibility and more robust partial text match
			            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			            WebElement bestsellersSection = wait.until(
			                ExpectedConditions.visibilityOfElementLocated(
			                    By.xpath("//*[contains(text(),'Bestsellers Toasties')]")
			                )
			            );

			            // Optional: add a short sleep or JS scroll to force any lazy loading
			            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bestsellersSection);

			            // Replace with the actual locator for bestseller products in that section!
			            List<WebElement> products = driver.findElements(By.cssSelector(".bestseller-product-class"));
			            if (products.size() == 0) {
			                throw new Exception("No bestseller products found in the section.");
			            }

			            for (WebElement product : products) {
			                WebElement name = product.findElement(By.cssSelector(".product-name"));
			                if (name.getText() == null || name.getText().trim().isEmpty()) {
			                    throw new Exception("Product name missing for a bestseller.");
			                }
			                WebElement img = product.findElement(By.cssSelector("img"));
			                String src = img.getAttribute("src");
			                if (src == null || src.isEmpty()) {
			                    throw new Exception("Product image missing for a bestseller.");
			                }
			                WebElement bestsellerLabel = product.findElement(By.cssSelector(".bestseller-label"));
			                if (!bestsellerLabel.isDisplayed()) {
			                    throw new Exception("Bestseller label missing for product: " + name.getText());
			                }
			            }
			            System.out.println("testcase passed");
			        } catch (Exception e) {
			            // Take screenshot on validation failure
			            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			            try {
			                FileHandler.copy(scrFile, new File("bestseller_error.png"));
			                System.out.println("Screenshot taken: bestseller_error.png");
			            } catch (IOException ioe) {
			                ioe.printStackTrace();
			            }
			            System.out.println("testcase failed: " + e.getMessage());
			        } finally {
			            if (driver != null) {
			                driver.quit();
			            }
			        }
			    }
			}
