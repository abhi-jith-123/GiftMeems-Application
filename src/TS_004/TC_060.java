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

public class TC_060 {

	
		 public static void main(String[] args) {
		        // Set up ChromeDriver path, if needed
		        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
		        WebDriver driver = new ChromeDriver();

		        try {
		            // Step 1: Open form page
		            driver.get("URL_OF_YOUR_FORM");

		            // Step 2: Fill First Name, Email, and Phone number (replace locators as needed)
		            driver.findElement(By.id("firstName")).sendKeys("John");
		            driver.findElement(By.id("email")).sendKeys("john.doe@example.com");
		            driver.findElement(By.id("phone")).sendKeys("1234567890");

		            // Step 3: Click Submit
		            driver.findElement(By.id("submitBtn")).click();

		            // Step 4: Validate success message or confirmation appears
		            // Adjust the locator to your application
		            WebElement successMsg = driver.findElement(By.id("successMessage"));
		            if (successMsg.isDisplayed() && successMsg.getText().contains("Success")) {
		                System.out.println("testcase passed");
		            } else {
		                throw new Exception("Success message not displayed or incorrect message text.");
		            }
		        } catch (Exception e) {
		            // Take screenshot on validation failure
		            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		            try {
		                FileHandler.copy(scrFile, new File("screenshot.png"));
		                System.out.println("Screenshot taken: screenshot.png");
		            } catch (IOException ioe) {
		                ioe.printStackTrace();
		            }
		            System.out.println("testcase failed: " + e.getMessage());
		        } finally {
		            // Close the WebDriver
		            if (driver != null) {
		                driver.quit();
		            }
		        }
		    
		

	}

}
