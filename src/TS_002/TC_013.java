package TS_002;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TC_013 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://meemees.in/");

            // Navigate to Toasties page via the top menu
            WebElement toastiesMenu = driver.findElement(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/toasties')]"));
            toastiesMenu.click();


            // Wait for TOASTIES page to load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='TOASTIES']")));

            // Open Sort By dropdown
            WebElement sortByDropdown = driver.findElement(By.xpath("//div[@class='cc-filters-container']"));
            sortByDropdown.click();

            // Select "Title, A-Z"
            WebElement titleAZOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='sort-by-2']")));
            titleAZOption.click();

            // Wait for products to refresh
            Thread.sleep(2500);

            // Get all product titles
            List<WebElement> productTitles = driver.findElements(By.xpath("//div[contains(@class,'product-block')]//a[contains(@class, 'product-block__title-link')]"));
            List<String> actualTitles = new ArrayList<>();
            for (WebElement titleEl : productTitles) {
                actualTitles.add(titleEl.getText().trim());
            }

            // Compare with sorted version
            List<String> sortedTitles = new ArrayList<>(actualTitles);
            Collections.sort(sortedTitles, String.CASE_INSENSITIVE_ORDER);

            if (!actualTitles.equals(sortedTitles)) {
                throw new Exception("Products are not sorted in alphabetical order (A to Z) by title.");
            }

            System.out.println("Testcase passed: Products are listed in alphabetical order (A to Z) by title.");
        } catch (Exception e) {
            System.out.println("Testcase failed: " + e.getMessage());
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);
                FileHandler.copy(source, new File("tc013_title_az_failure.png"));
                System.out.println("Screenshot taken for failure.");
            } catch (Exception ex) {
                System.out.println("Failed to capture screenshot: " + ex.getMessage());
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
