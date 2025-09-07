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

public class TC_028 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Go to Tubsters page
            driver.get("https://meemees.in/collections/tubsters");
            wait.until(ExpectedConditions.urlContains("/collections/tubsters"));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), 'tubsters')]")
            ));

            // Open "Sort By" dropdown
            WebElement sortByDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='cc-filters-container']")));
            sortByDropdown.click();

            // Select "Best Selling"
            WebElement bestSellingOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Best Selling') or @for='sort-by-1']")));
            bestSellingOption.click();

            // Wait for the products to update
            Thread.sleep(3000);

            // Get product names as a proof of result (if you have a way to validate the order, implement here)
            List<WebElement> productNamesElements = driver.findElements(
                By.xpath("//div[contains(@class,'product-title') or contains(@class,'card__heading')]"));
            ArrayList<String> actualNames = new ArrayList<>();
            for (WebElement product : productNamesElements) {
                String name = product.getText().trim();
                if (!name.isEmpty()) {
                    actualNames.add(name);
                }
            }

            // Print names as evidence (optional, for debug)
            /*for (String name : actualNames) {
                System.out.println(name);
            }*/

            // Test passes if the product list is not empty after sorting is applied
            if (actualNames.size() > 0) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("No products found after applying Best Selling sorting.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("Tubsters_BestSelling_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
