package TS_004;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_056 {

	
		
		  public static void main(String[] args) {
		        WebDriver driver = null;
		        try {
		            // Launch Chrome browser
		            driver = new ChromeDriver();
		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		            driver.manage().window().maximize();

		            // Step 1: Open the website
		            driver.get("https://meemees.in/");

		            // Step 2: Wait for popup to appear
		            Thread.sleep(5000); // static wait, replace with explicit wait if needed

		            // Step 3: Locate the "15% off" popup
		            WebElement popup = driver.findElement(By.xpath("//*[contains(text(),'15% off')]"));

		            // Validation
		            if (popup.isDisplayed()) {
		                System.out.println("Test case passed: '15% off' popup is visible.");
		            }

		        } catch (Exception e) {
		            System.out.println("Validation failed! Capturing screenshot...");

		            // Take screenshot if validation fails
		            try {
		                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		                FileHandler.copy(screenshot, new File("popup_validation_failure.png"));
		                System.out.println("Screenshot saved: popup_validation_failure.png");
		            } catch (IOException ioException) {
		                System.out.println("Failed to save screenshot: " + ioException.getMessage());
		            }
		        } finally {
		            // Close the browser
		            if (driver != null) {
		                driver.quit();
		            }
		        }
		    }
		
	}

