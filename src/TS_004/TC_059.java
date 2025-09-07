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

public class TC_059 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver = null;
	        try {
	            // Launch browser
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();
	            driver.get("https://meemees.in/");

	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	            // Step 1: Wait for popup and click to open signup form
	            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(text(),'15% off')]")));
	            popup.click();

	            // Step 2: Wait for signup form to be visible
	            WebElement signupForm = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//form[contains(@class,'signup')]")));

	            // Step 3: Click Submit without entering any data
	            WebElement submitBtn = signupForm.findElement(By.xpath(".//button[@type='submit']"));
	            submitBtn.click();

	            // Step 4: Validate error messages for mandatory fields
	            WebElement firstNameError = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(text(),'First Name') and contains(text(),'required')]")));
	            WebElement emailError = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(text(),'Email') and contains(text(),'required')]")));
	            WebElement phoneError = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(text(),'Phone') and contains(text(),'required')]")));

	            if (firstNameError.isDisplayed() && emailError.isDisplayed() && phoneError.isDisplayed()) {
	                System.out.println("Test case passed: Validation messages appear for all empty mandatory fields.");
	            }

	        } catch (Exception e) {
	            System.out.println("Validation failed! Capturing screenshot...");

	            // Take screenshot if validation fails
	            try {
	                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	                FileHandler.copy(screenshot, new File("mandatory_fields_failure.png"));
	                System.out.println("Screenshot saved: mandatory_fields_failure.png");
	            } catch (IOException ioException) {
	                System.out.println("Failed to save screenshot: " + ioException.getMessage());
	            }
	        } finally {
	            // Close browser
	            if (driver != null) {
	                driver.quit();
	            }
	        }
	    }
	

	}


