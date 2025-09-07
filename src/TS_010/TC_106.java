package TS_010;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_106 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            String[] clickableTexts = {
                "No Preservatives",
                "All Natural",
                "Hand Churned"
            };

            for (String text : clickableTexts) {
                // Locate the clickable text (case-sensitive, adjust XPath as needed)
                WebElement link = driver.findElement(By.xpath("//*[normalize-space(text())='" + text + "']"));
                link.click();
                Thread.sleep(3000); // Give time for page navigation

                // Check if the page source contains '404' or error message (basic broken link check)
                String pageSource = driver.getPageSource().toLowerCase();
                if (pageSource.contains("404") || pageSource.contains("page not found") ||
                        pageSource.contains("error") || pageSource.contains("not found")) {
                    throw new Exception("Clicking \"" + text + "\" led to a broken link or error page.");
                }
                // Optionally, also check URL for "404" or "error"
                String url = driver.getCurrentUrl().toLowerCase();
                if (url.contains("404") || url.contains("error")) {
                    throw new Exception("Clicking \"" + text + "\" led to a broken link or error page. URL: " + url);
                }
                // Navigate back for next link test
                driver.navigate().back();
                Thread.sleep(2000);
            }
            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_106_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
