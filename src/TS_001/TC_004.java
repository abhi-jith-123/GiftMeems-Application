package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_004 {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\GiftingMeemsWebApplication\\Driver\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            // Step 1: Open browser and go to URL
            driver.get("https://meemees.in/");
            driver.manage().window().maximize();

            // Step 2: Locate banner text element using XPath based on marquee classes
            WebElement banner = driver.findElement(By.xpath("//div[contains(@class,'marquee') and contains(@class,'marquee--animate')]"));

            String bannerText = banner.getText();
            System.out.println("🔎 Banner Text Found: " + bannerText);

            // Step 3: Validate text content (updated)
            if (bannerText.toLowerCase().contains("10% off") && bannerText.toLowerCase().contains("free shipping")) {
                System.out.println("✅ Testcase Passed: Banner text and offers are displayed correctly.");
            } else {
                throw new Exception("❌ Testcase Failed: Expected text not found in banner.\nActual Text: " + bannerText);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());

            // Take screenshot if validation fails
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(screenshot, new File("BannerText_Failure.png"));
                System.out.println("📸 Screenshot captured: BannerText_Failure.png");
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }

        } finally {
            // Close browser
            driver.quit();
            System.out.println("🔒 Browser closed.");
        }
    }
}
