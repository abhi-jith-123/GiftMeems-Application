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
import org.openqa.selenium.JavascriptExecutor;

public class TC_066 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            // Setup WebDriver
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://meemees.in/");
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

            // Scroll down to bring "Box of 4" button into view
            WebElement boxOf4 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Box of 4')]")));
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", boxOf4);

            // Click "Box of 4"
            boxOf4.click();

            // Scroll to price element if necessary
            WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='product-price']")));
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", priceElement);

            String displayedPrice = priceElement.getText();

            // Validation Statement (replace "EXPECTED_PRICE" with the actual price for Box of 4)
            String expectedPrice = "EXPECTED_PRICE"; // Example: "₹349"
            if (!displayedPrice.equals(expectedPrice)) {
                throw new AssertionError("Displayed price (" + displayedPrice + ") does not match expected (" + expectedPrice + ")");
            }
            System.out.println("Testcase passed: Price is correct for Box of 4.");
        } catch (Exception e) {
            try {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(screenshot, new File("BoxOf4_PriceValidation_Failed.png"));
                System.out.println("Validation failed. Screenshot captured.");
            } catch (IOException ioe) {
                System.out.println("Failed to capture screenshot. " + ioe.getMessage());
            }
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
