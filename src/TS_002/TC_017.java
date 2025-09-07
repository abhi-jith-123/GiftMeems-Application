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

public class TC_017 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            
            // 1. Navigate to Toasties page
            driver.findElement(By.linkText("TOASTIES")).click();
            Thread.sleep(2000);

            // 2. Click on "Sort By" dropdown
            WebElement sortByDropdown = driver.findElement(By.xpath("//span[@class='cc-sort-label md-down-hidden']"));
            sortByDropdown.click();
            Thread.sleep(1000);

            // 3. Select "Date, new to old" radio button
            WebElement dateNewToOldRadio = driver.findElement(By.id("sort-by-6"));
            dateNewToOldRadio.click();
            Thread.sleep(2000);

            // 4. Validation: Check if most recently added products appear first
            // This is example logic: Replace with correct locator to fetch product's date info if present
            List<WebElement> productElements = driver.findElements(By.className("product-item")); // Update with real class name

            // Example: Assume each product has a data-date attribute with ISO date
            String previousDate = "9999-12-31";
            for (WebElement product : productElements) {
                String dateStr = product.getAttribute("data-date"); // Replace with actual attribute
                if (dateStr != null && dateStr.compareTo(previousDate) > 0) {
                    throw new Exception("Products are not sorted by newest first.");
                }
                previousDate = dateStr;
            }
            System.out.println("testcase passed");
        } catch (Exception e) {
            // Screenshot on failure
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("TC_017_NewestFirstFailed.png"));
                System.out.println("Test case failed. Screenshot taken.");
            } catch (Exception ex) {
                System.out.println("Failed to save screenshot: " + ex.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}

