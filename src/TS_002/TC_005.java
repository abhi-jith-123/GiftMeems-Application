package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_005 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\GiftingMeemsWebApplication\\Driver\\chromedriver.exe");


	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        try {
	            // Step 1: Open browser and go to URL
	            driver.get("https://meemees.in/");
	            driver.manage().window().maximize();

	            // Step 2: Locate search icon (update locator based on site DOM)
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement searchIcon = wait.until(
	                    ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(@class, 'icon--header')]")));
	           

	            // Step 3: Validate if visible and clickable
	            if (searchIcon.isDisplayed() && searchIcon.isEnabled()) {
	                System.out.println("✅ Testcase Passed: Search icon is visible and clickable.");
	            } else {
	                throw new Exception("❌ Testcase Failed: Search icon is not visible/clickable.");
	            }

	        } catch (Exception e) {
	            System.out.println(e.getMessage());

	            // Capture screenshot on failure
	            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            try {
	                FileUtils.copyFile(screenshot, new File("SearchIcon_Failure.png"));
	                System.out.println("📸 Screenshot captured: SearchIcon_Failure.png");
	            } catch (IOException ioException) {
	                ioException.printStackTrace();
	            }

	        } finally {
	            // Close browser
	            driver.quit();
	            System.out.println("🔒 Browser closed.");
	        }
	    }
	

	}


