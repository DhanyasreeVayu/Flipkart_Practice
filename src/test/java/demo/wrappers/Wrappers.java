package demo.wrappers;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Wrappers {
    public WebDriver driver;

    // Overloaded: Launch browser with ChromeOptions
    public void launchBrowser(String url, ChromeOptions options) {
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    }

    // Launch Browser without options (for backward compatibility)
    public void launchBrowser(String url) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    }

    // Close Browser
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Safe Click
    public void clickElement(By locator) {
        try {
            driver.findElement(locator).click();
        } catch (Exception e) {
            System.out.println("Unable to click element: " + locator);
        }
    }

    // Type text
    public void enterText(By locator, String text) {
        try {
            WebElement element = driver.findElement(locator);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            System.out.println("Unable to enter text into: " + locator);
        }
    }

    // Press Enter
    public void pressEnter(By locator) {
        try {
            driver.findElement(locator).sendKeys(Keys.ENTER);
        } catch (Exception e) {
            System.out.println("Unable to press Enter: " + locator);
        }
    }

    // Wait helper
    public void waitFor(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
