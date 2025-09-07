package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_092 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for carousel to appear

            // Get product titles in initial state
            List<WebElement> initialProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (initialProducts.size() == 0) {
                throw new Exception("No products found in the carousel's initial state.");
            }
            String initialFirstTitle = initialProducts.get(0).getText();

            // Click the right arrow to move forward
            WebElement rightArrow = driver.findElement(By.xpath("//button[contains(@class,'right-arrow') or @aria-label='Next']"));
            rightArrow.click();
            Thread.sleep(3000); // Wait for next set

            // Ensure we moved forward
            List<WebElement> afterRightProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (afterRightProducts.size() == 0) {
                throw new Exception("No products after clicking right arrow.");
            }
            String afterRightFirstTitle = afterRightProducts.get(0).getText();
            if (afterRightFirstTitle.equals(initialFirstTitle)) {
                throw new Exception("Carousel did not move forward with right arrow.");
            }

            // Click the left arrow to return
            WebElement leftArrow = driver.findElement(By.xpath("//button[contains(@class,'left-arrow') or @aria-label='Previous']"));
            leftArrow.click();
            Thread.sleep(3000); // Wait for previous set

            // Get first product after moving left
            List<WebElement> afterLeftProducts = driver.findElements(By.xpath("//div[contains(@class,'product-card')]//div[contains(@class,'product-block__title')]"));
            if (afterLeftProducts.size() == 0) {
                throw new Exception("No products after clicking left arrow.");
            }
            String afterLeftFirstTitle = afterLeftProducts.get(0).getText();

            // Validation: Should match the original state
            if (!afterLeftFirstTitle.equals(initialFirstTitle)) {
                throw new Exception("Carousel did not return to the previous set after clicking left arrow.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_092_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
