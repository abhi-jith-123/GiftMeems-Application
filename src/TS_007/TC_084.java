package TS_007;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_084 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for carousel to load

            // Get initial set of product titles in the carousel
            List<WebElement> initialProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (initialProducts.size() == 0) {
                throw new Exception("No products found in carousel's initial set.");
            }
            String initialProductTitle = initialProducts.get(0).getText();

            // Click the right arrow button (navigate forward)
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();
            Thread.sleep(3000); // Wait for new set to load

            // Get a product title after navigating right
            List<WebElement> rightProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (rightProducts.size() == 0) {
                throw new Exception("No products found after clicking right arrow.");
            }
            String rightProductTitle = rightProducts.get(0).getText();
            if (initialProductTitle.equals(rightProductTitle)) {
                throw new Exception("Right arrow did not scroll carousel to the next set of products.");
            }

            // Click the left arrow button (navigate back)
            WebElement leftArrow = driver.findElement(By.xpath("//button[contains(@class,'left-arrow') or @aria-label='Previous']"));
            leftArrow.click();
            Thread.sleep(3000); // Wait for previous set to reappear

            // Get a product title after navigating left
            List<WebElement> returnedProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (returnedProducts.size() == 0) {
                throw new Exception("No products found after clicking left arrow.");
            }
            String returnedProductTitle = returnedProducts.get(0).getText();

            // Validate the previous set has reappeared
            if (!returnedProductTitle.equals(initialProductTitle)) {
                throw new Exception("Left arrow did not return to the previous product set.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_084_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

