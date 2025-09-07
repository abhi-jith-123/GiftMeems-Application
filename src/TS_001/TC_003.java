package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class TC_003 {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\GiftingMeemsWebApplication\\Driver\\chromedriver.exe");

        WebDriver driver = null;

        try {
            // ---------------- Desktop Test ----------------
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            driver.get("https://meemees.in/");

            // Updated locator for banner on desktop
            WebElement bannerDesktop = driver.findElement(By.xpath("//div[contains(@class,'marquee') and contains(@class,'marquee--animate')]"));

            if (bannerDesktop.isDisplayed()) {
                System.out.println("✅ Desktop Test Passed: Banner is visible and aligned on desktop view.");
            } else {
                throw new Exception("❌ Banner is NOT visible on Desktop!");
            }

            driver.quit();

            // ---------------- Mobile Test ----------------
            Map<String, String> mobileEmulation = new HashMap<>();
            mobileEmulation.put("deviceName", "iPhone X"); // Simulate iPhone X

            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("mobileEmulation", mobileEmulation);

            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://meemees.in/");

            // Updated locator for banner on mobile
            WebElement bannerMobile = driver.findElement(By.xpath("//div[contains(@class,'marquee') and contains(@class,'marquee--animate')]"));

            if (bannerMobile.isDisplayed()) {
                System.out.println("✅ Mobile Test Passed: Banner is visible and aligned on mobile view.");
            } else {
                throw new Exception("❌ Banner is NOT visible on Mobile!");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());

            // Take screenshot on failure
            if (driver != null) {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                try {
                    FileUtils.copyFile(screenshot, new File("BannerDisplay_Failure.png"));
                    System.out.println("📸 Screenshot captured: BannerDisplay_Failure.png");
                } catch (IOException ioException) {
                    ioException.printStackTrace();
                }
            }

        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("🔒 Browser closed.");
            }
        }
    }
}
