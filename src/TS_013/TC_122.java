package TS_013;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_122 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Wait for page to load

            // Scroll to the footer to ensure the link is visible
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);

            // Locate the PRIVACY POLICY link in the footer (update XPath if needed)
            WebElement privacyLink = driver.findElement(By.xpath("//footer//a[normalize-space(text())='PRIVACY POLICY']"));
            privacyLink.click();
            Thread.sleep(3000);

            // Validate Privacy Policy page by URL or heading/content
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            if (!currentUrl.contains("privacy")) {
                throw new Exception("Not navigated to the Privacy Policy page. Got URL: " + currentUrl);
            }

            // Verify presence of policy text (update xxPath/keywords for your policy section)
            WebElement policyContent = driver.findElement(By.xpath("//*[contains(text(),'Privacy Policy') or contains(text(),'privacy policy') or contains(@class,'policy')]"));
            if (!policyContent.isDisplayed()) {
                throw new Exception("Privacy Policy content not visible on the page.");
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_122_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
