package TS_002;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class TC_011 {

	
		 public static void main(String[] args) {
		        WebDriver driver = null;
		        try {
		            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
		            driver = new ChromeDriver();
		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		            driver.get("https://meemees.in/");

		            // Click TOASTIES in the top menu
		            WebElement toastiesMenu = driver.findElement(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/toasties')]"));
		            toastiesMenu.click();

		            // Wait for redirect and Toasties page heading (TOASTIES) to appear
		            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//h1[contains(text(),'TOASTIES')]"))
		            );

		            // Validate the current URL contains '/collections/toasties' and heading is displayed
		            if (!driver.getCurrentUrl().contains("/collections/toasties") || !heading.isDisplayed()) {
		                throw new Exception("Did not redirect to Toasties page after clicking menu.");
		            }

		            System.out.println("Testcase passed: Redirected to Toasties page after clicking menu.");
		        } catch (Exception e) {
		            System.out.println("Testcase failed: " + e.getMessage());
		            try {
		                TakesScreenshot ts = (TakesScreenshot) driver;
		                File source = ts.getScreenshotAs(OutputType.FILE);
		                FileHandler.copy(source, new File("toasties_menu_failure.png"));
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


