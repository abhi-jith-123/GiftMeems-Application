package TS_010;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class TC_105 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\eclipse-workspace\\IntroSeleniumProject\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://meemees.in/");
            Thread.sleep(4000); // Let page load

            String[] linkTexts = {
                "No Preservatives",
                "All Natural",
                "Hand Churned"
            };

            for (String text : linkTexts) {
                // Find the clickable text (case-sensitive, adjust XPath if needed)
                WebElement link = driver.findElement(By.xpath("//*[normalize-space(text())='" + text + "']"));

                // Get initial styles
                String initialColor = link.getCssValue("color");
                String initialTextDec = link.getCssValue("text-decoration-line");
                String initialCursor = link.getCssValue("cursor");

                // Hover the element
                new Actions(driver).moveToElement(link).perform();
                Thread.sleep(800);

                // Get styles after hover
                String hoverColor = link.getCssValue("color");
                String hoverTextDec = link.getCssValue("text-decoration-line");
                String hoverCursor = link.getCssValue("cursor");

                boolean changed = false;
                // Check if any key style changed (color, underline/text-decoration, or cursor pointer)
                if (!initialColor.equals(hoverColor)) {
                    changed = true;
                }
                else if (!initialTextDec.equals(hoverTextDec)) {
                    changed = true;
                }
                else if (!initialCursor.equals(hoverCursor)) {
                    changed = true;
                }
                // Alternatively specifically check for pointer
                else if (!hoverCursor.equals("pointer")) {
                    throw new Exception("Hovering over \"" + text + "\" did not show pointer cursor or style change (cursor: " + hoverCursor + ")");
                }

                if (!changed && !hoverCursor.equals("pointer")) {
                    throw new Exception("Hovering over \"" + text + "\" did not visibly change style");
                }
            }

            System.out.println("testcase passed");
        } catch (Exception e) {
            File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            try {
                FileHandler.copy(scrFile, new File("TC_105_failure.png"));
            } catch (IOException ioe) {
                System.out.println("Screenshot capture failed: " + ioe.getMessage());
            }
            System.out.println("Testcase failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}

