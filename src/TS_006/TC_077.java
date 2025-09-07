package TS_006;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_077 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for products to load

            // Get initial visible product titles (update XPath for titles)
            List<WebElement> initialProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (initialProducts.size() == 0) {
                throw new Exception("No products found in initial view!");
            }
            String firstProductTitle = initialProducts.get(0).getText();

            // Click the right arrow for carousel/slider (update XPath for right arrow)
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();

            Thread.sleep(3000); // Let new products appear

            // Get visible product titles after scrolling
            List<WebElement> newProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (newProducts.size() == 0) {
                throw new Exception("No products visible after clicking the right arrow!");
            }
            String newFirstProductTitle = newProducts.get(0).getText();

            // Validate that the new set is different from the previous set
            if (firstProductTitle.equals(newFirstProductTitle)) {
                throw new Exception("Right arrow did not scroll to a new set of products!");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            // Screenshot on failure
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_077_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

