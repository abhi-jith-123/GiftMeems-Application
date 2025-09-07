package TS_002;//works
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
import java.util.List;
import java.util.ArrayList;

public class TC_021 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Open Toasties page sorted by Best Selling
            driver.get("https://meemees.in/collections/toasties?sort_by=best-selling");

            // Navigate to Roleys page via menu link
            WebElement roleysLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='site-nav__link' and contains(@href,'/collections/roleys')]")));
            roleysLink.click();

            // Wait until page loads with relevant heading or unique element
            wait.until(ExpectedConditions.urlContains("/collections/roleys"));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h1[contains(text(),'Roleys')]")));

            // Open "Sort By" dropdown
            WebElement sortByDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cc-filters-container']")));
            sortByDropdown.click();

            // Select "Title, A-Z"
            WebElement titleAZOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='sort-by-2']")));
            titleAZOption.click();

            // Validate products sorted alphabetically by product name
            List<WebElement> productNamesElements = driver.findElements(By.xpath("//div[contains(@class,'product-title') or contains(@class,'card__heading')]"));
            ArrayList<String> actualNames = new ArrayList<>();
            for (WebElement product : productNamesElements) {
                String name = product.getText().trim();
                if (!name.isEmpty()) {
                    actualNames.add(name);
                }
            }

            ArrayList<String> sortedNames = new ArrayList<>(actualNames);
            sortedNames.sort(String::compareToIgnoreCase);

            if (actualNames.equals(sortedNames)) {
                System.out.println("testcase passed");
            } else {
                throw new Exception("Products are not sorted alphabetically (A-Z) by name.");
            }
        } catch (Exception e) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("Roleys_Sort_TitleAZ_Failed.png"));
                System.out.println("Test case failed. Screenshot taken. " + e.getMessage());
            } catch (Exception ioEx) {
                System.out.println("Failed to save screenshot: " + ioEx.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}
