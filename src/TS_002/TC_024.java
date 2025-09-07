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

public class TC_024 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Navigate directly to Roleys page
            driver.get("https://meemees.in/collections/roleys");

            // Wait for Roleys heading
            wait.until(ExpectedConditions.urlContains("/collections/roleys"));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(translate(text(), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'ROLEYS')]")
            ));

            // Open "Sort By" dropdown
            WebElement sortByDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='cc-filters-container']")
            ));
            sortByDropdown.click();

            // Select "Price, High to Low" (update the 'for' attribute if needed)
            WebElement highToLowOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='sort-by-4' or contains(.,'Price, High to low') or contains(.,'Price, high to low')]")
            ));
            highToLowOption.click();

            // Wait to allow sorting to take effect
            Thread.sleep(3000);

            // Collect product prices
            List<WebElement> priceElements = driver.findElements(
                By.xpath("//div[contains(@class,'product-card')]//span[contains(@class,'price') and not(contains(@class,'compare-at'))]")
            );
            ArrayList<Double> actualPrices = new ArrayList<>();
            for (WebElement priceEl : priceElements) {
                String priceTxt = priceEl.getText().replaceAll("[^0-9.]", ""); // Remove all except numbers and dots
                if (!priceTxt.isEmpty()) {
                    actualPrices.add(Double.parseDouble(priceTxt));
                }
            }

            // Validate descending price order
            boolean isDescending = true;
            for (int i = 0; i < actualPrices.size() - 1; i++) {
                if (actualPrices.get(i) < actualPrices.get(i + 1)) {
                    isDescending = false;
                    break;
                }
            }

            if (isDescending) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Products are not sorted in descending order by price.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("Roleys_Sort_PriceHighLow_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
