package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_123 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Scroll to the footer so the link is visible
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate SHIPPING DETAILS link in footer
            WebElement shippingLink = driver.findElement(By.xpath("//footer//a[normalize-space(text())='SHIPPING DETAILS']"));
            shippingLink.click();
            Thread.sleep(3000);

            // Validate the URL or content to make sure it's the Shipping Details page
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("shipping")) {
                throw new Exception("Not navigated to a Shipping Details page. URL: " + currentUrl);
            }

            // Validate shipping information is visible (customize XPath as per your shipping details section)
            WebElement shippingContent = driver.findElement(By.xpath("//*[contains(text(),'Shipping') or contains(text(),'shipping') or contains(@class,'shipping')]"));
            if (!shippingContent.isDisplayed()) {
                throw new Exception("Shipping details are not visible on the page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_123_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
