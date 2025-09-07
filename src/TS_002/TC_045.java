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

public class TC_045 {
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

            // Select "Title, A-Z"
            WebElement titleAZOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Title, A-Z') or @for='sort-by-3']")));
            titleAZOption.click();

            // Wait for products to re-render after sorting is applied
            Thread.sleep(3000);

            // Get product names
            List<WebElement> productNamesElements = driver.findElements(
                By.xpath("//div[contains(@class,'product-title') or contains(@class,'card__heading')]"));
            ArrayList<String> actualNames = new ArrayList<>();
            for (WebElement product : productNamesElements) {
                String name = product.getText().trim();
                if (!name.isEmpty()) {
                    actualNames.add(name);
                }
            }

            // Check if names are in ascending (A-Z) order
            ArrayList<String> sortedNames = new ArrayList<>(actualNames);
            sortedNames.sort(String::compareToIgnoreCase);

            if (actualNames.equals(sortedNames)) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Products are not sorted alphabetically (A-Z) by name.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("BestSellers_Sort_TitleAZ_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
