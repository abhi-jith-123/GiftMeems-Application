package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.Set;

public class TC_129 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Locate the Instagram icon/link (update XPath if needed; searches for links with Instagram in href)
            WebElement instaLink = driver.findElement(By.xpath("//a[contains(@href,'instagram.com') or contains(@aria-label, 'Instagram') or contains(@title, 'Instagram')]"));

            // Store original window
            String originalWindow = driver.getWindowHandle();

            // Click link (should open Instagram profile in new tab or window)
            instaLink.click();
            Thread.sleep(3000);

            // Switch to new window
            Set<String> windowHandles = driver.getWindowHandles();
            for (String handle : windowHandles) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
            Thread.sleep(2000);

            // Confirm correct navigation: URL contains instagram.com
            String instaUrl = driver.getCurrentUrl().toLowerCase();
            if (!instaUrl.contains("instagram.com")) {
                throw new Exception("Did not navigate to Instagram page. Got URL: " + instaUrl);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_129_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
