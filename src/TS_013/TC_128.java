package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_128 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let the page load

            // Locate the email address link (update XPath/email as needed)
            WebElement mailLink = driver.findElement(By.xpath("//a[contains(@href, 'mailto:yes@scoopsomemore.com') or contains(text(),'yes@scoopsomemore.com')]"));

            // Validate the href attribute starts with mailto:
            String href = mailLink.getAttribute("href");
            if (href == null || !href.toLowerCase().startsWith("mailto:yes@scoopsomemore.com")) {
                throw new Exception("Email link does not have a proper 'mailto' URI. Found: " + href);
            }

            // Click the mailto link (would launch mail app on local device)
            mailLink.click();
            Thread.sleep(1000);

            // Verify navigation (browser should move to mailto: url)
            String attemptedUrl = driver.getCurrentUrl();
            if (!attemptedUrl.toLowerCase().startsWith("mailto:yes@scoopsomemore.com")) {
                throw new Exception("Browser did not attempt to open the mailto link. URL: " + attemptedUrl);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_128_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
