package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_125 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Scroll to footer for visibility
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate REFUND POLICY link in footer
            WebElement refundPolicyLink = driver.findElement(By.xpath("//footer//a[normalize-space(text())='REFUND POLICY']"));
            refundPolicyLink.click();
            Thread.sleep(3000);

            // Validate URL or page content for Refund Policy
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("refund")) {
                throw new Exception("Not navigated to the Refund Policy page. Got URL: " + currentUrl);
            }

            // Validate Refund Policy page contains refund policy content
            WebElement refundContent = driver.findElement(By.xpath("//*[contains(text(),'Refund Policy') or contains(text(),'refund policy') or contains(@class,'refund')]"));
            if (!refundContent.isDisplayed()) {
                throw new Exception("Refund Policy content not visible on the page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_125_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
