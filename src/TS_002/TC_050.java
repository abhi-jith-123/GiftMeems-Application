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

public class TC_050 {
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

            // Select "Date, Old to New"
            WebElement oldToNewOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Date, Old to New') or @for='sort-by-8']")));
            oldToNewOption.click();

            // Wait for products to re-render after sorting is applied
            Thread.sleep(3000);

            // Extract date attribute from each product card (customize attribute if needed)
            List<WebElement> productCards = driver.findElements(
                By.xpath("//div[contains(@class,'product-card')]"));
            ArrayList<Long> dateLongs = new ArrayList<>();
            for (WebElement product : productCards) {
                String dateStr = product.getAttribute("data-product-date");
                if (dateStr != null && !dateStr.isEmpty()) {
                    try {
                        dateLongs.add(Long.parseLong(dateStr.replaceAll("[^0-9]", "")));
                    } catch (Exception ex) {
                        throw new Exception("Could not parse date string: " + dateStr);
                    }
                }
            }

            // Check if dates are in ascending (oldest first) order
            boolean isAscending = true;
            for (int i = 0; i < dateLongs.size() - 1; i++) {
                if (dateLongs.get(i) > dateLongs.get(i + 1)) {
                    isAscending = false;
                    break;
                }
            }

            if (isAscending && dateLongs.size() > 1) {
                System.out.println("testcase passed");
            } else if (dateLongs.size() <= 1) {
                throw new Exception("Insufficient or no date attributes extracted for sorting validation.");
            } else {
                throw new Exception("Products are not sorted with oldest first (Date, Old to New).");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("BestSellers_Sort_DateOldToNew_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
