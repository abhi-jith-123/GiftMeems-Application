package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import org.apache.commons.io.FileUtils;

public class TC_019 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            
            // Click on ROLEYS in the top menu using XPath from screenshot
            WebElement roleysMenu = driver.findElement(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/roleys')]"));
            roleysMenu.click();
            Thread.sleep(2000);

            // Validation: Check redirect to Roleys page by heading text
            WebElement heading = driver.findElement(By.xpath("//h1[text()='ROLEYS']"));
            if (heading.isDisplayed()) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Roleys page heading not found, redirect failed.");
            }
        } catch (Exception e) {
            // Screenshot on failure
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("TC_019_RoleysRedirectFailed.png"));
                System.out.println("Test case failed. Screenshot taken.");
            } catch (Exception ex) {
                System.out.println("Failed to save screenshot: " + ex.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
