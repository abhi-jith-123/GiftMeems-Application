
package TS_005;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class TC_065 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://meemees.in/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Select "Box of 2"
            WebElement boxOf2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Box of 2')]")));
            boxOf2.click();

            // Observe displayed price
            WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='product-price']")));
            String displayedPrice = priceElement.getText();

            // Validation - Replace "EXPECTED_PRICE" with the actual expected value
            String expectedPrice = "EXPECTED_PRICE"; // Example: "₹199"
            if (!displayedPrice.equals(expectedPrice)) {
                throw new AssertionError("Displayed price (" + displayedPrice + ") does not match expected (" + expectedPrice + ")");
            }

            // If test passes
            System.out.println("Testcase passed: Price is correct for Box of 2.");

        } catch (Exception e) {
            // Take screenshot if validation fails
            try {
                File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(screenshot, new File("BoxOf2_PriceValidation_Failed.png"));
                System.out.println("Validation failed. Screenshot captured.");
            } catch (IOException ioe) {
                System.out.println("Failed to capture screenshot." + ioe.getMessage());
            }
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }


	}


