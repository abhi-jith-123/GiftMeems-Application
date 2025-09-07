package TS_005;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;
import java.util.List;
public class TC_072 {


		 public static void main(String[] args) {
		        WebDriver driver = null;
		        try {
		            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
		            driver = new ChromeDriver();
		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		            driver.get("https://meemees.in/");

		            // Go to last product set by clicking right arrow till disabled
		            WebElement nextArrow;
		            do {
		                nextArrow = driver.findElement(By.xpath("//button[contains(@class,'slick-arrow') and contains(@class,'next')]"));
		                String isDisabled = nextArrow.getAttribute("aria-disabled");
		                if (isDisabled != null && isDisabled.equals("true")) break;
		                nextArrow.click();
		                Thread.sleep(1000);
		            } while (true);

		            // Capture product info at the last set
		            List<WebElement> productsLast = driver.findElements(By.xpath("//div[contains(@class,'product-block') and contains(@class,'slick-active')]"));
		            String firstProductLast = productsLast.get(0).getText();

		            // Find and click the left arrow (prev)
		            WebElement prevArrow = driver.findElement(By.xpath("//button[contains(@class,'slick-arrow') and contains(@class,'prev')]"));
		            String prevDisabled = prevArrow.getAttribute("aria-disabled");
		            if (prevDisabled != null && prevDisabled.equals("true")) {
		                throw new Exception("Previous arrow is disabled, can't move back.");
		            }
		            prevArrow.click();
		            Thread.sleep(2000);

		            // Capture the set after clicking prev
		            List<WebElement> productsAfterPrev = driver.findElements(By.xpath("//div[contains(@class,'product-block') and contains(@class,'slick-active')]"));
		            String firstProductAfterPrev = productsAfterPrev.get(0).getText();

		            // Validate we have moved back (products are different)
		            if (firstProductLast.equals(firstProductAfterPrev)) {
		                throw new Exception("Previous set of products did not display after clicking left arrow.");
		            }

		            System.out.println("Testcase passed: Previous set of products displayed in the carousel.");
		        } catch (Exception e) {
		            System.out.println("Testcase failed: " + e.getMessage());
		            try {
		                TakesScreenshot ts = (TakesScreenshot) driver;
		                File source = ts.getScreenshotAs(OutputType.FILE);
		                FileHandler.copy(source, new File("carousel_previous_failure.png"));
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
