package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.time.Duration;

public class TC_052 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // Go to main site
            driver.get("https://meemees.in/");
            WebElement celebrationsMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@class='site-nav__link' and contains(normalize-space(.),'Celebrations')]")
            ));

            // Hover over "Celebrations"
            Actions actions = new Actions(driver);
            actions.moveToElement(celebrationsMenu).perform();

            // Wait for Gifting link in dropdown and click
            WebElement giftingLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'site-nav__dropdown')]//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gifting')]")
            ));
            giftingLink.click();

            // Validate redirection (adjust URL/heading check for your site's actual destination)
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/collections/gifting"),  // adjust if your URL pattern is different
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h1[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gifting')]"))
            ));

            System.out.println("testcase passed");
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("Celebrations_Gifting_Redirection_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
