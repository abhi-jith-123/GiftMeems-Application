package TS_010;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.interactions.Actions;
import java.io.File;
import java.io.IOException;

public class TC_104 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page load

            String[][] clickableTextsAndUrls = {
                {"No Preservatives", "no-preservative"},
                {"All Natural", "all-natural"},
                {"Hand Churned", "hand-churned"}
            };

            for (String[] test : clickableTextsAndUrls) {
                String featureText = test[0];
                String expectedUrlPart = test[1];

                // Find the feature text link (exact match, adjust XPath if partial match/other element)
                WebElement elem = driver.findElement(By.xpath("//*[normalize-space(text())='" + featureText + "']"));
                // Optional: hover for UX (doesn't affect click)
                new Actions(driver).moveToElement(elem).perform();
                Thread.sleep(500);

                elem.click();
                Thread.sleep(3000);

                String currentUrl = driver.getCurrentUrl().toLowerCase();
                if (!currentUrl.contains(expectedUrlPart)) {
                    throw new Exception("\"" + featureText + "\" did not redirect to expected detail page. URL: " + currentUrl);
                }
                // Go back to main page for the next test
                driver.navigate().back();
                Thread.sleep(3000);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_104_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
