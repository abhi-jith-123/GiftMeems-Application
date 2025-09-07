package TS_005;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;

public class TC_063 {

		public static void main(String[] args) {
	        WebDriver driver = new ChromeDriver();
	        try {
	            driver.manage().window().maximize();
	            driver.get("https://meemees.in/"); // Replace with actual URL

	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	            // Step 1: Locate and click "Box of 2"
	            WebElement boxOf2 = wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("//*[contains(text(),'Box of 2')]")));
	            boxOf2.click();

	            // Step 2: Validation - Check if "Box of 2" is highlighted/selected
	            // Example: check if it has "selected" class or attribute
	            String className = boxOf2.getAttribute("class");

	            if (className.contains("selected")) {
	                System.out.println("Testcase Passed: 'Box of 2' is highlighted and remains selected.");
	            } else {
	                throw new AssertionError("'Box of 2' is not selected!");
	            }

	        } catch (Exception e) {
	            System.out.println("Validation failed: " + e.getMessage());

	            // Take screenshot on failure
	            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            try {
	                FileUtils.copyFile(screenshot, new File("BoxOf2_Failure.png"));
	                System.out.println("Screenshot saved: BoxOf2_Failure.png");
	            } catch (IOException ioException) {
	                ioException.printStackTrace();
	            }

	        } finally {
	            // Close the browser always
	            driver.quit();
	        }
	    }
	
	}


