package TS_010;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_103 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Locate the clickable "WHY MEEMEE’S?" text (update XPath if needed)
            WebElement whyMeemees = driver.findElement(By.xpath("//*[normalize-space(text())='WHY MEEMEE’S?']"));

            // Hover over the text (optional, but included as per steps)
            Actions actions = new Actions(driver);
            actions.moveToElement(whyMeemees).perform();
            Thread.sleep(1000);

            // Click the text
            whyMeemees.click();
            Thread.sleep(3000);

            // Validation (change expected URL substring as needed)
            String currentUrl = driver.getCurrentUrl();
            if (!currentUrl.toLowerCase().contains("why-meemees")) {
                throw new Exception("Redirection failed. Current URL: " + currentUrl);
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_103_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
