package TS_009;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_099 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Find the first product card and image
            WebElement product = driver.findElement(By.xpath("(//div[contains(@class,'product-card')])[1]"));
            WebElement img = product.findElement(By.xpath(".//img"));

            // Get initial image src
            String initialSrc = img.getAttribute("src");

            // Hover over product image
            Actions actions = new Actions(driver);
            actions.moveToElement(img).perform();
            Thread.sleep(2000); // Allow image to change

            // Get src after hover
            String hoverSrc = img.getAttribute("src");

            if (initialSrc.equals(hoverSrc)) {
                throw new Exception("Image did not change after hovering! Both src: " + initialSrc);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_099_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
