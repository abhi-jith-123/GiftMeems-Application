package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_121 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Scroll to the footer to ensure the link is visible
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate the CONTACT link in the footer (update XPath if needed)
            WebElement contactLink = driver.findElement(By.xpath("//footer//a[normalize-space(text())='CONTACT']"));
            contactLink.click();
            Thread.sleep(3000);

            // Validate Contact page by URL or content (customize for your site)
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("contact")) {
                throw new Exception("Not navigated to a Contact page. Got URL: " + currentUrl);
            }

            // Optionally verify contact form or contact details present
            WebElement contactContent = driver.findElement(By.xpath("//*[contains(text(),'Contact') or contains(text(),'contact') or contains(@class,'contact')]"));
            if (!contactContent.isDisplayed()) {
                throw new Exception("Contact form/details not visible on the Contact page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_121_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
