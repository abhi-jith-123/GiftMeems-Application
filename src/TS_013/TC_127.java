package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_127 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the phone number link (update XPath and number if needed)
            WebElement phoneLink = driver.findElement(By.xpath("//a[contains(text(),'+91 98330 15376') or contains(@href,'tel:+919833015376')]"));

            // Validation: href should be tel:+91XXXXXXX
            String href = phoneLink.getAttribute("href");
            if (href == null || !href.startsWith("tel:")) {
                throw new Exception("Phone number link does not have a valid 'tel:' URI. Found: " + href);
            }
            if (!href.contains("9833015376")) {
                throw new Exception("Phone number in link does not match expected (+91 98330 15376). Found: " + href);
            }

            // Click the link (in real device this would launch dialer)
            phoneLink.click();
            Thread.sleep(1000);

            // Validation: After clicking, browser attempts to open 'tel:' link (can check URL startsWith 'tel:')
            String attemptedUrl = driver.getCurrentUrl();
            if (!attemptedUrl.startsWith("tel:")) {
                throw new Exception("Browser did not attempt to open tel: link after click. URL: " + attemptedUrl);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_127_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
