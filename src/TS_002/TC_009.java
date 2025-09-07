package TS_002;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class TC_009 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver = null;
	        try {
	            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
	            driver = new ChromeDriver();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            driver.get("https://meemees.in/");

	            // Click the search icon in the header
	            WebElement searchIcon = driver.findElement(By.xpath("//a[contains(@class,'search-form-open')]"));
	            searchIcon.click();

	            // Wait for the search input box to be visible (adjust input selector as needed)
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement searchInput = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='search' or @type='text']"))
	            );

	            if (!searchInput.isDisplayed()) {
	                throw new Exception("Search input box did not appear after clicking search icon.");
	            }

	            System.out.println("Testcase passed: Search input box opened.");
	        } catch (Exception e) {
	            System.out.println("Testcase failed: " + e.getMessage());
	            try {
	                TakesScreenshot ts = (TakesScreenshot) driver;
	                File source = ts.getScreenshotAs(OutputType.FILE);
	                FileHandler.copy(source, new File("search_icon_failure.png"));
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


