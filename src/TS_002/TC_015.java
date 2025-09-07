package TS_002;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TC_015 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://meemees.in/");

            // Navigate to Toasties page via the top menu
            WebElement toastiesMenu = driver.findElement(By.xpath("//a[contains(@class, 'site-nav__link') and contains(@href,'/collections/toasties')]"));
            toastiesMenu.click();

            // Wait for TOASTIES page to load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'TOASTIES')]")));

            // Open Sort By dropdown
            WebElement sortByDropdown = driver.findElement(By.xpath("//summary[contains(@class,'cc-filter__toggle')]"));
            sortByDropdown.click();

            // Select "Price, low to high"
            WebElement priceLowHighOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@type='radio' and @value='price-ascending']")));
            priceLowHighOption.click();

            // Wait for products to refresh
            Thread.sleep(2500);

            // Get all product prices
            List<WebElement> priceElements = driver.findElements(
                By.xpath("//div[contains(@class,'product-block')]//span[contains(@class,'product-block__price')]")
            );
            List<Double> actualPrices = new ArrayList<>();
            for (WebElement priceEl : priceElements) {
                // Remove Rs., spaces, commas, etc.
                String priceText = priceEl.getText().replaceAll("[^0-9.]", "");
                if (!priceText.isEmpty()) {
                    actualPrices.add(Double.parseDouble(priceText));
                }
            }

            // Compare with sorted version
            List<Double> sortedPrices = new ArrayList<>(actualPrices);
            Collections.sort(sortedPrices);

            if (!actualPrices.equals(sortedPrices)) {
                throw new Exception("Products are not sorted by price in ascending order (low to high).");
            }

            System.out.println("Testcase passed: Products are arranged from lowest to highest price.");
        } catch (Exception e) {
            System.out.println("Testcase failed: " + e.getMessage());
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);
                FileHandler.copy(source, new File("tc015_price_low_high_failure.png"));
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
