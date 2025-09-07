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
import java.util.ArrayList;
import java.util.Collections;

public class TC_022 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");

            // Navigate to Roleys page from the top menu
            WebElement roleysLink = driver.findElement(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/roleys')]"));
            roleysLink.click();
            Thread.sleep(2000);

            // Open "Sort By" dropdown and select "Title, Z-A"
            WebElement sortByDropdown = driver.findElement(By.xpath("//span[contains(text(),'SORT BY')]"));
            sortByDropdown.click();
            Thread.sleep(1000);

            WebElement titleZARadio = driver.findElement(By.id("sort-by-3"));
            titleZARadio.click();
            Thread.sleep(2000);

            // Validation: Check products are listed in reverse alphabetical order (Z-A)
            List<WebElement> productNames = driver.findElements(By.xpath("//div[contains(@class,'product-title') or contains(@class,'card__heading')]"));
            ArrayList<String> names = new ArrayList<>();
            for (WebElement el : productNames) {
                String name = el.getText().trim();
                if (!name.isEmpty()) {
                    names.add(name);
                }
            }

            ArrayList<String> sortedNames = new ArrayList<>(names);
            Collections.sort(sortedNames, String.CASE_INSENSITIVE_ORDER.reversed());

            if (names.equals(sortedNames)) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Products are not listed in reverse alphabetical order (Z-A) by name.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("TC_022_ZAAlphabeticalSortFailed.png"));
                System.out.println("Test case failed. Screenshot taken.");
            } catch (Exception ex) {
                System.out.println("Failed to save screenshot: " + ex.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
