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
import java.util.Collections;

public class TC_038 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // Go to Ice Cream Cakes page
            driver.get("https://meemees.in/collections/ice-cream-cakes");
            wait.until(ExpectedConditions.urlContains("/collections/ice-cream-cakes"));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@href=\"/collections/ice-cream-cakes\"]"))
            );

            // Open "Sort By" dropdown
            WebElement sortByDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='cc-filters-container']")));
            sortByDropdown.click();

            // Select "Title, Z-A"
            WebElement titleZAOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Title, Z-A') or @for='sort-by-3']")));
            titleZAOption.click();

            // Wait for products to re-render after sorting is applied
            Thread.sleep(3000);

            // Get product names (titles/headings)
            List<WebElement> productNamesElements = driver.findElements(
                By.xpath("//div[contains(@class,'product-title') or contains(@class,'card__heading')]"));
            ArrayList<String> actualNames = new ArrayList<>();
            for (WebElement product : productNamesElements) {
                String name = product.getText().trim();
                if (!name.isEmpty()) {
                    actualNames.add(name);
                }
            }

            // Check if names are in descending (Z-A) order
            ArrayList<String> sortedNames = new ArrayList<>(actualNames);
            sortedNames.sort(String::compareToIgnoreCase);
            Collections.reverse(sortedNames);

            if (actualNames.equals(sortedNames)) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Products are not sorted in reverse alphabetical (Z-A) order by name.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("IceCreamCakes_Sort_TitleZA_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
