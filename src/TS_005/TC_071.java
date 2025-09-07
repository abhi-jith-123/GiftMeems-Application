package TS_005;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class TC_071 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver = null;
	        try {
	            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
	            driver = new ChromeDriver();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            driver.get("https://meemees.in/");

	            // 1. Capture product names/titles visible before click
	            List<WebElement> visibleProductsBefore = driver.findElements(By.xpath("//div[contains(@class,'product-block') and not(contains(@class,'slick-cloned')) and contains(@class,'slick-active')]"));
	            String firstProductBefore = visibleProductsBefore.get(0).getText();

	            // 2. Locate the right arrow navigation button (update class if necessary)
	            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'slick-arrow') and contains(@class,'next')]"));

	            // 3. Click the right arrow
	            rightArrow.click();

	            // 4. Wait briefly for carousel to animate (explicit wait is best in real scenarios)
	            Thread.sleep(2000);

	            // 5. Capture visible products after click
	            List<WebElement> visibleProductsAfter = driver.findElements(By.xpath("//div[contains(@class,'product-block') and not(contains(@class,'slick-cloned')) and contains(@class,'slick-active')]"));
	            String firstProductAfter = visibleProductsAfter.get(0).getText();

	            // 6. Validate
	            if(firstProductBefore.equals(firstProductAfter)) {
	                throw new Exception("Next set of products did not display after clicking right arrow.");
	            }

	            System.out.println("Testcase passed: Next set of products displayed in the carousel.");

	        } catch (Exception e) {
	            System.out.println("Testcase failed: " + e.getMessage());
	            try {
	                TakesScreenshot ts = (TakesScreenshot) driver;
	                File source = ts.getScreenshotAs(OutputType.FILE);
	                FileHandler.copy(source, new File("carousel_next_failure.png"));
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


