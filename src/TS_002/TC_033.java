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

public class TC_033 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // Go to Tubsters page
            driver.get("https://meemees.in/collections/tubsters");

            // Wait for Tubsters page heading
            wait.until(ExpectedConditions.urlContains("/collections/tubsters"));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), 'tubsters')]")
            ));

            // Open "Sort By" dropdown
            WebElement sortByDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='cc-filters-container']")));
            sortByDropdown.click();

            // Select "Date, New to Old"
            WebElement dateNewToOldOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Date, New to Old') or @for='sort-by-6']")));
            dateNewToOldOption.click();

            // Wait for sorting to process
            Thread.sleep(3000);

            // Find product cards
            List<WebElement> productCards = driver.findElements(
                By.xpath("//div[contains(@class,'product-card')]")
            );
            ArrayList<String> dateValues = new ArrayList<>();
            for (WebElement product : productCards) {
                // Try to extract date info (e.g., data-product-date, adjust as per your DOM)
                String dateStr = product.getAttribute("data-product-date");
                if (dateStr != null && !dateStr.isEmpty()) {
                    dateValues.add(dateStr);
                }
            }

            // Parse dates to long values for comparison, adjust parsing for your date format if needed
            ArrayList<Long> dateLongs = new ArrayList<>();
            for (String dateStr : dateValues) {
                try {
                    dateLongs.add(Long.parseLong(dateStr.replaceAll("[^0-9]", "")));
                } catch (Exception ex) {
                    throw new Exception("Could not parse date string: " + dateStr);
                }
            }

            // Check descending date order (newest first)
            boolean isDescending = true;
            for (int i = 0; i < dateLongs.size() - 1; i++) {
                if (dateLongs.get(i) < dateLongs.get(i + 1)) {
                    isDescending = false;
                    break;
                }
            }

            if (isDescending && dateLongs.size() > 1) {
                System.out.println("testcase passed");
            } else if (dateLongs.size() <= 1) {
                throw new Exception("Insufficient or no date attributes extracted for sorting validation.");
            } else {
                throw new Exception("Products are not sorted with newest first (Date, New to Old).");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("Tubsters_Sort_DateNewToOld_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
