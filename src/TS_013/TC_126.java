package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_126 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Scroll to footer for link visibility
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate TERMS & CONDITIONS link in footer
            WebElement termsLink = driver.findElement(By.xpath("//footer//a[contains(text(),'TERMS') and contains(text(),'CONDITIONS')]"));
            termsLink.click();
            Thread.sleep(3000);

            // Validate the URL or content for T&C page
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("terms")) {
                throw new Exception("Not navigated to the Terms & Conditions page. URL: " + currentUrl);
            }

            // Validate T&C content visible (customize XPath as per your T&C content)
            WebElement tncContent = driver.findElement(By.xpath("//*[contains(text(),'Terms') or contains(text(),'terms') or contains(@class,'terms')]"));
            if (!tncContent.isDisplayed()) {
                throw new Exception("Terms & Conditions content not visible on the page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_126_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

