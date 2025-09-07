package TS_010;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_102 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            String[] promoTexts = {
                "WHY MEEMEE’S?",
                "Honest Ice Cream That Is Honestly Good",
                "No Preservatives",
                "All Natural",
                "Hand Churned"
            };

            for (String expected : promoTexts) {
                // Finds element containing the expected text (case-sensitive, adjust as needed)
                WebElement elem = driver.findElement(By.xpath("//*[normalize-space(text())='" + expected + "']"));
                if (!elem.isDisplayed()) {
                    throw new Exception("Promotional text not visible: \"" + expected + "\"");
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_102_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
