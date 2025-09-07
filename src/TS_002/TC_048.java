package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

public class TC_048 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // Go to Best Sellers page
            driver.get("https://meemees.in/collections/best-sellers");
            wait.until(ExpectedConditions.urlContains("/collections/best-sellers"));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'best sellers')]"))
            );

            // Open "Sort By" dropdown
            WebElement sortByDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='cc-filters-container']")));
            sortByDropdown.click();

            // Select "Price, High to Low"
            WebElement highToLowOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Price, High to Low') or @for='sort-by-6']")));
            highToLowOption.click();

            // Wait for products to re-render after sorting is applied
            Thread.sleep(3000);

            // Get all product prices (actual price, not compare-at/strike-through)
            List<WebElement> priceElements = driver.findElements(
                By.xpath("//div[contains(@class,'product-card')]//span[contains(@class,'price') and not(contains(@class,'compare-at'))]")
            );
            ArrayList<Double> actualPrices = new ArrayList<>();
            for (WebElement priceEl : priceElements) {
                String priceText = priceEl.getText().replaceAll("[^0-9.]", "");
                if (!priceText.isEmpty()) {
                    actualPrices.add(Double.parseDouble(priceText));
                }
            }

            // Check if prices are in descending order
            boolean isDescending = true;
            for (int i = 0; i < actualPrices.size() - 1; i++) {
                if (actualPrices.get(i) < actualPrices.get(i + 1)) {
                    isDescending = false;
                    break;
                }
            }

            if (isDescending && actualPrices.size() > 0) {
                System.out.println("testcase passed");
            } else if (actualPrices.size() == 0) {
                throw new Exception("No product prices found to validate sorting.");
            } else {
                throw new Exception("Products are not sorted by descending price (High to Low).");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("BestSellers_Sort_PriceHighLow_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
