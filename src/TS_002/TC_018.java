package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.util.List;

public class TC_018 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            
            // 1. Navigate to Toasties page
            driver.findElement(By.linkText("TOASTIES")).click();
            Thread.sleep(2000);

            // 2. Click on "Sort By" dropdown
            WebElement sortByDropdown = driver.findElement(By.xpath("//span[contains(text(),'SORT BY')]"));
            sortByDropdown.click();
            Thread.sleep(1000);

            // 3. Select "Date, old to new" radio button
            WebElement dateOldToNewRadio = driver.findElement(By.id("sort-by-7"));
            dateOldToNewRadio.click();
            Thread.sleep(2000);

            // 4. Validation: Check if oldest products appear first
            // Example logic: Adjust 'product-item' and 'data-date' for actual site attributes if available
            List<WebElement> productElements = driver.findElements(By.className("product-item")); // Update as needed

            // Assume each product has a data-date attribute with ISO date (e.g., "2023-01-15")
            String previousDate = "0000-01-01";
            for (WebElement product : productElements) {
                String dateStr = product.getAttribute("data-date");
                if (dateStr != null && dateStr.compareTo(previousDate) < 0) {
                    throw new Exception("Products are not sorted by oldest first.");
                }
                previousDate = dateStr;
            }
            System.out.println("testcase passed");
        } catch (Exception e) {
            // Screenshot on failure
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("TC_018_OldestFirstFailed.png"));
                System.out.println("Test case failed. Screenshot taken.");
            } catch (Exception ex) {
                System.out.println("Failed to save screenshot: " + ex.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
