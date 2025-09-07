package TS_008;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_086 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for banner/page to load

            // Locate the banner with the expected text
            String bannerText = "Have Your Cake & Ice Cream Too! It’s your birthday, why stop at a scoop?";
            WebElement banner = driver.findElement(By.xpath("//*[contains(text(),'Have Your Cake') and contains(text(),'Ice Cream Too')]"));

            if (!banner.isDisplayed()) {
                throw new Exception("Banner is not visible on the page.");
            }

            String actualText = banner.getText().trim();
            // Normalize whitespace for robust comparison
            if (!actualText.replaceAll("\\s+", " ").equalsIgnoreCase(bannerText.replaceAll("\\s+", " "))) {
                throw new Exception("Banner text does not match expected text. Found: \"" + actualText + "\"");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_086_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
