package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.Duration;

public class TC_054 {

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Set path to chromedriver.exe
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\GiftingMeemsWebApplication\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            // Maximize browser window
            driver.manage().window().maximize();

            // Implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Navigate to site
            driver.get("https://meemees.in/");

            // Locate the "Rolling Out" banner text
            WebElement bannerText = driver.findElement(By.xpath("//h2[contains(text(),'Rolling Out')]"));

            // Validation
            if (bannerText.isDisplayed()) {
                System.out.println("✅ Test Case Passed: 'Rolling Out' banner is visible on the homepage.");
            } else {
                throw new Exception("❌ Test Case Failed: 'Rolling Out' banner is NOT visible.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());

            // Take screenshot on failure
            try {
                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dest = new File("C:\\Users\\abhij\\eclipse-workspace\\GiftingMeemsWebApplication\\Screenshots\\RollingOutBannerFail_" + timeStamp + ".png");
                FileHandler.copy(src, dest);
                System.out.println("📸 Screenshot saved at: " + dest.getAbsolutePath());
            } catch (IOException io) {
                System.out.println("⚠️ Screenshot capture failed: " + io.getMessage());
            }

        } finally {
            // Close driver
            if (driver != null) {
                driver.quit();
                System.out.println("🔒 Browser closed.");
            }
        }
    }
}
