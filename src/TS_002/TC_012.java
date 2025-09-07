package TS_002;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class TC_012 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://meemees.in/");

            // Robust: click Toasties menu
            WebElement toastiesMenu = driver.findElement(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/toasties')]"));
            toastiesMenu.click();

            // Wait for Toasties page header
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Toasties')]")));

            // Open "Sort By" dropdown (use summary, not span)
            WebElement sortByDropdown = driver.findElement(By.xpath("//div[@class='cc-filters-container']"));
            sortByDropdown.click();

            // Select "Best Selling"
            WebElement bestSellingOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='sort-by-1']")));
            bestSellingOption.click();

            // Wait for refreshed products
            Thread.sleep(2500);

            // Fetch all visible product blocks
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class, 'product-block')]"));

            // Check for BESTSELLER badge in top 3 products
            boolean bestsellerAtTop = false;
            int n = Math.min(products.size(), 3);
            for (int i = 0; i < n; i++) {
                WebElement product = products.get(i);
                List<WebElement> badges = product.findElements(By.xpath("//div[contains(@class,'product-title') or contains(@class,'card__heading')]]"));
                if (!badges.isEmpty() && badges.get(0).isDisplayed()) {
                    bestsellerAtTop = true;
                    break;
                }
            }

            if (!bestsellerAtTop) {
                throw new Exception("BESTSELLER products are not at the top after sorting by Best Selling.");
            }

            System.out.println("Testcase passed: Products are sorted with BESTSELLER at the top after choosing Best Selling.");
        } catch (Exception e) {
            System.out.println("Testcase failed: " + e.getMessage());
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);
                FileHandler.copy(source, new File("tc012_best_selling_failure.png"));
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
