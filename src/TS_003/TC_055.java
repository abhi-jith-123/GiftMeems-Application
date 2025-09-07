package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TC_055 {

    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            // Set path to chromedriver.exe (update path as per your PC)
    		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");

        	driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Step 1: Go to website
            driver.get("https://meemeees.in/");

            // Step 2: Click on "Click Now" button
            driver.findElement(By.xpath("//a[contains(text(),'Click Now')]")).click();

            // Step 3: Validation
            try {
                String currentUrl = driver.getCurrentUrl();
                if (currentUrl.contains("roleys")) {
                    System.out.println("✅ Test Case Passed: Redirected to Roleys product/category page.");
                } else {
                    throw new Exception("❌ Validation Failed: Not redirected to Roleys page.");
                }
            } catch (Exception e) {
                // Take Screenshot if validation fails
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);

                // Add timestamp to screenshot name
                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String destPath = System.getProperty("user.dir") + "/screenshot_failed_" + timestamp + ".png";

                FileUtils.copyFile(src, new File(destPath));
                System.out.println("📸 Screenshot captured: " + destPath);
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
