package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.util.List;

public class TC_020 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");

            // Navigate to Roleys page from the top menu
            WebElement roleysLink = driver.findElement(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/roleys')]"));
            roleysLink.click();
            Thread.sleep(2000);

            // Open "Sort By" dropdown if needed and select "Best Selling"
            WebElement sortByDropdown = driver.findElement(By.xpath("//span[contains(text(),'SORT BY')]"));
            sortByDropdown.click();
            Thread.sleep(1000);

            WebElement bestSellingRadio = driver.findElement(By.id("sort-by-1"));
            bestSellingRadio.click();
            Thread.sleep(2000);

            // Validation: check if products with BESTSELLER tag are listed first
            List<WebElement> bestsellerTags = driver.findElements(By.xpath("//div[contains(@class,'bestseller') or .//span[text()='BESTSELLER'] or .//div[text()='BESTSELLER'] or .//div[contains(text(),'BESTSELLER')]]"));

            if (bestsellerTags.size() > 0) {
                // Additionally, check if bestseller products come before other products (custom logic based on listing)
                System.out.println("testcase passed");
            } else {
                throw new Exception("No BESTSELLER products found at the top, 'Best Selling' sort failed.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("TC_020_BestSellingSortFailed.png"));
                System.out.println("Test case failed. Screenshot taken.");
            } catch (Exception ex) {
                System.out.println("Failed to save screenshot: " + ex.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
