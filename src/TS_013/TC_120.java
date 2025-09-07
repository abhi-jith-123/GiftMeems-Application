package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_120 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Scroll to the footer to ensure the link is visible
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate the ABOUT US link in the footer (update XPath if needed)
            WebElement aboutUsLink = driver.findElement(By.xpath("//footer//a[normalize-space(text())='ABOUT US']"));
            aboutUsLink.click();
            Thread.sleep(3000);

            // Validate About Us page by URL or heading/content (customize based on actual site)
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("about")) {
                throw new Exception("Not navigated to an About Us page. Got URL: " + currentUrl);
            }

            // Optionally, verify the About Us company info heading or content
            WebElement aboutHeading = driver.findElement(By.xpath("//*[contains(text(),'About Us') or contains(text(),'about us')]"));
            if (!aboutHeading.isDisplayed()) {
                throw new Exception("About Us heading/content not visible on the page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_120_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
