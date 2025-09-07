package TS_004;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_058 {

	   public static void main(String[] args) {
	        WebDriver driver = null;
	        try {
	            // Launch Chrome browser
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();

	            // Step 1: Open the website
	            driver.get("https://meemees.in/");

	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	            // Step 2: Wait for the "15% off" popup to appear
	            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(text(),'15% off')]")));

	            // Step 3: Click on the popup to open the signup form
	            popup.click();

	            // Step 4: Validate signup form fields are visible
	            WebElement signupForm = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//form[contains(@class,'signup') or //input[@type='email']]")));

	            if (signupForm.isDisplayed()) {
	                System.out.println("Test case passed: Signup form with fields is visible.");
	            }

	        } catch (Exception e) {
	            System.out.println("Validation failed! Capturing screenshot...");

	            // Take screenshot if validation fails
	            try {
	                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	                FileHandler.copy(screenshot, new File("signup_form_failure.png"));
	                System.out.println("Screenshot saved: signup_form_failure.png");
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


