package TS_006;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TC_076 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            // Find all product cards (update XPath as needed)
            List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'product-card')]"));
            if (products.size() == 0) {
                throw new Exception("No products found to check for 'NEW LAUNCH' label.");
            }

            for (WebElement product : products) {
                // Check if this product has a "NEW LAUNCH" label (update XPath as needed)
                List<WebElement> newLabel = product.findElements(By.xpath(".//*[contains(translate(text(), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'NEW LAUNCH')]"));

                // IF the product is expected to be new, it must have the label.
                // This example assumes the only 'new' indicator is the label's presence;
                // for more complex checks, you would need more product metadata.
                if (isProductNew(product)) { // Replace or expand this check as needed
                    if (newLabel.size() == 0) {
                        throw new Exception("'NEW LAUNCH' label missing for a new product.");
                    }
                }
                // Optionally: ensure non-new products do not have the label
                // else {
                //     if (newLabel.size() > 0) {
                //         throw new Exception("'NEW LAUNCH' label shown for a non-new product.");
                //     }
                // }
            }
            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_076_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    // Placeholder: implement logic to determine if a product is new
    public static boolean isProductNew(WebElement product) {
        // Without specific site info, this demo checks ONLY for the "NEW LAUNCH" label presence
        // Replace this with your way of knowing what's a "new" product!
        List<WebElement> newLabel = product.findElements(By.xpath(".//*[contains(translate(text(), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'NEW LAUNCH')]"));
        return newLabel.size() > 0;
    }
}
