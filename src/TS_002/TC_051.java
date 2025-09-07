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

public class TC_051 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Open site
            driver.get("https://meemees.in/");
            WebElement celebrationsMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@class='site-nav__link' and contains(normalize-space(.),'Celebrations')]")
            ));

            // Hover over CELEBRATIONS menu
            Actions actions = new Actions(driver);
            actions.moveToElement(celebrationsMenu).perform();

            // Wait for dropdown with Gifting and Events to appear
            WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'site-nav__dropdown') and descendant::a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gifting')] and descendant::a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'events')]]")
            ));

            // Validate dropdown contains both "Gifting" and "Events"
            WebElement giftingLink = dropdown.findElement(
                By.xpath(".//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gifting')]"));
            WebElement eventsLink = dropdown.findElement(
                By.xpath(".//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'events')]"));

            if (giftingLink.isDisplayed() && eventsLink.isDisplayed()) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Dropdown did not contain both Gifting and Events.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("Celebrations_Dropdown_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
