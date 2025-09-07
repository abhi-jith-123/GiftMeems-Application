package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_057 {

    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            // Launch Chrome browser
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Step 1: Open the website
            driver.get("https://meemees.in/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));

            // Step 2: Wait for the popup button (15% off) to appear
            WebElement popupTrigger = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//button[@aria-label='15% off']")));
            popupTrigger.click();

            // Step 3: Click on the close (X) button inside popup
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'close') or contains(text(),'×')]")));
            closeBtn.click();

            // Step 4: Validate popup disappears
            wait.until(ExpectedConditions.invisibilityOf(closeBtn));

            // If reached here → popup successfully dismissed
            System.out.println("Test case passed: Popup dismissed successfully.");

        } catch (Exception e) {
            System.out.println("Validation failed! Capturing screenshot...");

            // Take screenshot if validation fails
            try {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(screenshot, new File("popup_dismiss_failure.png"));
                System.out.println("Screenshot saved: popup_dismiss_failure.png");
            } catch (IOException ioException) {
                System.out.println("Failed to save screenshot: " + ioException.getMessage());
            }
        } finally {
            // Close the browser
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
