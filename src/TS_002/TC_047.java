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

public class TC_047 {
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

            // Select "Price, Low to High"
            WebElement lowToHighOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Price, Low to High') or @for='sort-by-5']")));
            lowToHighOption.click();

            // Wait for products to re-render after sorting is applied
            Thread.sleep(3000);

            // Get all product prices (actual selling price, not strike-through/compare-at)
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

            // Check if prices are in ascending order
            boolean isAscending = true;
            for (int i = 0; i < actualPrices.size() - 1; i++) {
                if (actualPrices.get(i) > actualPrices.get(i + 1)) {
                    isAscending = false;
                    break;
                }
            }

            if (isAscending && actualPrices.size() > 0) {
                System.out.println("testcase passed");
            } else if (actualPrices.size() == 0) {
                throw new Exception("No product prices found to validate sorting.");
            } else {
                throw new Exception("Products are not sorted by ascending price (Low to High).");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("BestSellers_Sort_PriceLowHigh_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}

