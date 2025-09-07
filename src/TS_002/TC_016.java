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

public class TC_016 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            
            // 1. Navigate to Toasties page (Replace with actual navigation if needed)
            driver.findElement(By.linkText("TOASTIES")).click();
            Thread.sleep(2000); // Wait for page to load

            // 2. Click on "Sort By" dropdown
            WebElement sortByDropdown = driver.findElement(By.xpath("//select[@id='sorter']"));
            sortByDropdown.click();
            Thread.sleep(1000);

            // 3. Select "Price, High to Low"
            sortByDropdown.findElement(By.xpath("//option[contains(text(),'Price, High to Low')]")).click();
            Thread.sleep(2000);
            
            // 4. Fetch product prices and validate they are in descending order
            List<WebElement> priceElements = driver.findElements(By.xpath("//span[@class='price']"));
            double previousPrice = Double.MAX_VALUE;
            for (WebElement priceElement : priceElements) {
                String priceText = priceElement.getText().replaceAll("[^\\d.]", ""); // Remove currency symbol
                double currentPrice = Double.parseDouble(priceText);
                if (currentPrice > previousPrice) {
                    throw new Exception("Products are not sorted by price in descending order");
                }
                previousPrice = currentPrice;
            }
            System.out.println("testcase passed");
        } catch (Exception e) {
            // Screenshot on failure
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(srcFile, new File("SortPriceValidationFailed.png"));
                System.out.println("Test case failed. Screenshot taken.");
            } catch (Exception ex) {
                System.out.println("Failed to save screenshot: " + ex.getMessage());
            }
        } finally {
            driver.quit();
        }
    }
}

