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


public class TC_006 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\GiftingMeemsWebApplication\\Driver\\chromedriver.exe");


	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        try {
	            // Step 1: Open browser and go to URL
	            driver.get("https://meemees.in/");
	            driver.manage().window().maximize();

	            // Step 2: Locate cart icon and badge (update locators if needed)
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement cartIcon = wait.until(
	                    ExpectedConditions.presenceOfElementLocated(By.xpath(("//div[@class='cart-count-bubble']"))));
	            

	            WebElement badge = driver.findElement(By.xpath(("//div[@class='cart-count-bubble']")));

	            // Step 3: Validate visibility and badge text
	            if (cartIcon.isDisplayed() && badge.isDisplayed()) {
	                String badgeCount = badge.getText().trim();
	                if (!badgeCount.isEmpty()) {
	                    System.out.println("✅ Testcase Passed: Cart icon is visible with badge count = " + badgeCount);
	                } else {
	                    throw new Exception("❌ Testcase Failed: Cart badge is empty.");
	                }
	            } else {
	                throw new Exception("❌ Testcase Failed: Cart icon or badge not visible.");
	            }

	        } catch (Exception e) {
	            System.out.println(e.getMessage());

	            // Take screenshot if validation fails
	            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            try {
	                FileUtils.copyFile(screenshot, new File("CartIconBadge_Failure.png"));
	                System.out.println("📸 Screenshot captured: CartIconBadge_Failure.png");
	            } catch (IOException ioException) {
	                ioException.printStackTrace();
	            }

	        } finally {
	            // Step 4: Close browser
	            driver.quit();
	            System.out.println("🔒 Browser closed.");
	        }
	    }
	

	}


