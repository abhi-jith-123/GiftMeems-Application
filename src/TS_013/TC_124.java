package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_124 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Scroll to the footer to ensure link is visible
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate STORE LOCATOR link in footer
            WebElement storeLocatorLink = driver.findElement(By.xpath("//footer//a[normalize-space(text())='STORE LOCATOR']"));
            storeLocatorLink.click();
            Thread.sleep(3000);

            // Validate the URL or content to confirm Store Locator page loaded
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("locator") && !currentUrl.contains("store")) {
                throw new Exception("Not navigated to a Store Locator page. URL: " + currentUrl);
            }

            // Validate store search/map section is visible (update XPath for your page)
            WebElement mapOrSearch = driver.findElement(By.xpath("//*[contains(text(),'Store Locator') or contains(text(),'store locator') or contains(@class,'locator') or contains(@class,'map')]"));
            if (!mapOrSearch.isDisplayed()) {
                throw new Exception("Store search/map section not visible on the Store Locator page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_124_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
