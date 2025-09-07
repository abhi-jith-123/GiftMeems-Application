package TS_002;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;

public class TC_008 {


		public static void main(String[] args) {
	        WebDriver driver = null;
	        try {
	            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
	            driver = new ChromeDriver();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            driver.get("https://meemees.in/");

	            // Find and click the MeeMee's logo in the heade
	            WebElement logo = driver.findElement(By.xpath("//a[@href='/' and contains(@class, 'site-logo')]"));
	            logo.click();


	            // Optional: Wait for redirect (could use explicit wait if header/text is dynamic)
	            Thread.sleep(2000);

	            // Validation: check URL or a header text
	            String currentUrl = driver.getCurrentUrl();
	            if (!currentUrl.equals("https://meemees.in/")) {
	                throw new Exception("Did not redirect to the home page after clicking the logo.");
	            }

	            // Alternatively (optionally check for content that indicates landing on the rolling out page)
	            WebElement rollingOutHeader = driver.findElement(By.xpath("//a[@href='/' and contains(@class, 'site-logo')]"));
	            if (!rollingOutHeader.isDisplayed()) {
	                throw new Exception("Home page (Rolling Out page) header not displayed after clicking the logo.");
	            }

	            System.out.println("Testcase passed: Redirected to rolling out (home) page after clicking logo.");
	        } catch (Exception e) {
	            System.out.println("Testcase failed: " + e.getMessage());
	            try {
	                TakesScreenshot ts = (TakesScreenshot) driver;
	                File source = ts.getScreenshotAs(OutputType.FILE);
	                FileHandler.copy(source, new File("logo_redirect_failure.png"));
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


