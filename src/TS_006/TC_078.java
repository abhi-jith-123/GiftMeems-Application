package TS_006;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_078 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Get initial products' titles
            List<WebElement> initialProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (initialProducts.size() == 0) {
                throw new Exception("No products found in initial view.");
            }
            String firstProductTitle = initialProducts.get(0).getText();

            // Click right arrow to go forward (update XPath for right arrow)
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();
            Thread.sleep(3000); // Wait for next product set

            // Get products' titles after right arrow click
            List<WebElement> afterRightProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (afterRightProducts.size() == 0) {
                throw new Exception("No products after clicking right arrow.");
            }
            String rightProductTitle = afterRightProducts.get(0).getText();
            if (firstProductTitle.equals(rightProductTitle)) {
                throw new Exception("Right arrow did not show next product set.");
            }

            // Click left arrow to go back (update XPath for left arrow)
            WebElement leftArrow = driver.findElement(By.xpath("//button[contains(@class,'left-arrow') or @aria-label='Previous']"));
            leftArrow.click();
            Thread.sleep(3000); // Wait for previous products to re-load

            // Get products' titles after left arrow click
            List<WebElement> afterLeftProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (afterLeftProducts.size() == 0) {
                throw new Exception("No products after clicking left arrow.");
            }
            String leftProductTitle = afterLeftProducts.get(0).getText();

            // Validate that left arrow brought back the initial set
            if (!firstProductTitle.equals(leftProductTitle)) {
                throw new Exception("Left arrow did not return to previous product set.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_075_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
