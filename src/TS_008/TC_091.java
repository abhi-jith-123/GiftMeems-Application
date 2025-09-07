package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_091 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for carousel load

            // Get product names/titles in initial view
            List<WebElement> initialProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (initialProducts.size() == 0) {
                throw new Exception("No product cards found in initial view.");
            }
            String firstInitialTitle = initialProducts.get(0).getText();

            // Click right arrow button (update XPath if needed for actual right-arrow)
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();
            Thread.sleep(3000); // Wait for carousel update

            // Get product names after clicking right arrow
            List<WebElement> nextProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (nextProducts.size() == 0) {
                throw new Exception("No product cards found after clicking right arrow.");
            }
            String firstNextTitle = nextProducts.get(0).getText();

            // Validate the new visible set is not the same as the previous one
            if (firstInitialTitle.equals(firstNextTitle)) {
                throw new Exception("Carousel did not load next set of products.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            // Screenshot on failure
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_091_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
