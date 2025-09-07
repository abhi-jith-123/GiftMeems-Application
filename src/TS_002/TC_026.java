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

public class TC_026 {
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

            // Select "Date, Old to New" (update the 'for' attribute or label text as needed)
            WebElement dateOldToNewOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Date, Old to New') or @for='sort-by-8']")
            ));
            dateOldToNewOption.click();

            // Wait for sorting to apply
            Thread.sleep(3000);

            // Find all product cards
            List<WebElement> productCards = driver.findElements(
                By.xpath("//div[contains(@class,'product-card')]")
            );

            ArrayList<String> dateValues = new ArrayList<>();
            for (WebElement product : productCards) {
                // Extract date attribute (e.g., data-product-date); update if your site uses a different attribute or visible label
                String dateStr = product.getAttribute("data-product-date");
                if (dateStr != null && !dateStr.isEmpty()) {
                    dateValues.add(dateStr);
                }
            }

            ArrayList<Long> dateLongs = new ArrayList<>();
            for (String dateStr : dateValues) {
                // Parse to long; adjust if your format is different (timestamps, ISO yyyymmdd, etc.)
                try {
                    dateLongs.add(Long.parseLong(dateStr.replaceAll("[^0-9]", "")));
                } catch (Exception ex) {
                    throw new Exception("Could not parse date string: " + dateStr);
                }
            }

            // Check ascending date order (oldest first)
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
                FileUtils.copyFile(srcFile, new File("Roleys_Sort_DateOldToNew_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
