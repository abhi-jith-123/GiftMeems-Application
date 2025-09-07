package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.time.Duration;

public class TC_002 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // 1. Open homepage
            driver.get("https://meemees.in/");

            // 2. Wait for the scrolling marquee banner to be visible
            WebElement marqueeBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'marquee') and contains(@class,'marquee--animate')]")
            ));

            // 3. Find banner clickable link (<a>) if any, else fallback to marquee div
            WebElement bannerLink;
            try {
                bannerLink = marqueeBanner.findElement(By.xpath(".//a"));
            } catch (Exception e) {
                bannerLink = marqueeBanner;
            }

            // 4. Click the banner link or area
            bannerLink.click();

            // 5. Wait for promotional offer content (adjust XPath/text to your promo content)
            WebElement promoContent = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Get 10% OFF') or contains(text(),'FREE SHIPPING')]")
            ));

            // 6. Validate promo content is shown
            if (promoContent.isDisplayed()) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Promotional content not visible after clicking banner.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("BannerRedirection_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
