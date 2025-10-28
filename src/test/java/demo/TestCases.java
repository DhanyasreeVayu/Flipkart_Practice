package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    Wrappers sw;
    ChromeDriver driver;

    @BeforeTest
    public void startBrowser() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        sw = new Wrappers();
        sw.launchBrowser("https://www.flipkart.com", options);
    }

    @Test(priority = 1)
    public void testCase01() {
        try {
            // // Step 1: Close login popup if displayed
            // try {
            //     sw.clickElement(By.xpath("//span[@role='button']"));
            // } catch (Exception e) {
            //     System.out.println("Login popup not displayed.");
            // }

            // Step 2: Search for "Washing Machine"
            sw.enterText(By.name("q"), "Washing Machine");
            sw.pressEnter(By.name("q"));
            sw.waitFor(3000);

            // Step 3: Sort by Popularity
            try {
                sw.clickElement(By.xpath("//div[contains(text(),'Popularity')]"));
                sw.waitFor(3000);
            } catch (Exception e) {
                System.out.println("Sort by Popularity option not found.");
            }

            // Step 4: Get all product ratings
            List<WebElement> ratings = sw.driver.findElements(By.xpath("//div[@class='XQDdHH']"));
            int count = 0;
            for (WebElement element : ratings) {
                try {
                    double rating = Double.parseDouble(element.getText());
                    if (rating <= 4.0) {
                        count++;
                    }
                } catch (Exception ignore) {}
            }

            // Step 5: Print the result
            System.out.println("Number of items with rating <= 4.0: " + count);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 2)
    public void testCase02() {
        WebDriverWait wait = new WebDriverWait(sw.driver, Duration.ofSeconds(10));
        try {
            // Step 1: Go to Flipkart home
            sw.driver.get("https://www.flipkart.com");
            
            // Step 2: Cancel login popup if displayed
            Actions action = new Actions(sw.driver);
            action.moveByOffset(10, 10).click().perform();

            sw.waitFor(2000);
            WebElement searchBox = sw.driver.findElement(By.name("q"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
            System.out.println("Search box is visible.");
            // searchBox.sendKeys("iPhone");
            // sw.pressEnter(By.name("q"));

            // Step 3: Search for "iPhone"
            sw.enterText(By.name("q"), "iPhone");
            sw.pressEnter(By.name("q"));
            sw.waitFor(3000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='WOvzF4']")));
            System.out.println("Search results loaded.");

            // Step 4: Fetch titles and discounts
            List<WebElement> titles = sw.driver.findElements(By.xpath("//div[@class='KzDlHZ']"));

            for(WebElement title:titles) {
                System.out.println("Title: " + title.getText());
            }

            List<WebElement> discounts = sw.driver.findElements(By.xpath("//div[@class='n5vj9c']"));
            for(WebElement discount:discounts) {
                String offer = discount.getText();
                if(offer.contains("off")) {
                System.out.println("Discount: " + offer);
                }   
            }

            // // Step 5: Locate all product containers
            // List<WebElement> products = sw.driver.findElements(By.cssSelector("div._1AtVbE"));

            // int count = 0;
            // for (WebElement product : products) {
            //     try {
            //         // Get title
            //         String title = product.findElement(By.cssSelector("a.s1Q9rs, div._4rR01T")).getText();

            //         // Get discount text like "20% off"
            //         WebElement discountElement = product.findElement(By.cssSelector("div._3Ay6Sb span"));
            //         String discountText = discountElement.getText().replace("% off", "").trim();

            //         int discountValue = Integer.parseInt(discountText);

            //         if (discountValue > 17) {
            //             System.out.println("Product: " + title + " | Discount: " + discountValue + "% off");
            //             count++;
            //         }

            //     } catch (Exception e) {
            //         // Skip items without discount info
            //     }
            // }

            // System.out.println("Total items with discount > 17%: " + count);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 3)
    public void testCase03() {
        try {
            sw.driver.get("https://www.flipkart.com");
            // try { sw.clickElement(By.xpath("//button[contains(text(),'✕')]")); } 
            // catch (Exception e) { System.out.println("Login popup not displayed."); }

            sw.enterText(By.name("q"), "Coffee Mug");
            sw.pressEnter(By.name("q"));
            sw.waitFor(4000);

            // Select 4star & above filter
            try {
                sw.clickElement(By.xpath("//div[contains(text(),'4star & above')]"));
                sw.waitFor(3000);
            } catch (Exception e) {
                System.out.println("4star & above filter not found.");
            }

            // Get all titles, review counts, and image URLs
            List<WebElement> titles = sw.driver.findElements(By.xpath("//a[@class='wjcEIp']"));
            List<WebElement> reviews = sw.driver.findElements(By.xpath("//span[contains(text(),'Ratings') or contains(text(),'Ratings &')]"));
            List<WebElement> images = sw.driver.findElements(By.xpath("//img[@class='DByuf4']"));

            // Store info in a list of maps
            List<Map<String, Object>> items = new ArrayList<>();
            for (int i = 0; i < Math.min(Math.min(titles.size(), reviews.size()), images.size()); i++) {
                try {
                    String title = titles.get(i).getText();
                    String reviewText = reviews.get(i).getText().replaceAll("[^0-9]", "");
                    int reviewCount = reviewText.isEmpty() ? 0 : Integer.parseInt(reviewText);
                    String imageURL = images.get(i).getAttribute("src");

                    Map<String, Object> map = new HashMap<>();
                    map.put("title", title);
                    map.put("reviews", reviewCount);
                    map.put("image", imageURL);
                    items.add(map);
                } catch (Exception ignore) {}
            }

            // Sort by number of reviews (descending)
            items.sort((a, b) -> ((Integer)b.get("reviews")).compareTo((Integer)a.get("reviews")));

            // Print top 5
            System.out.println("------ Top 5 Coffee Mugs (4★ & above) by Reviews ------");
            for (int i = 0; i < Math.min(5, items.size()); i++) {
                Map<String, Object> item = items.get(i);
                System.out.println((i+1) + ". " + item.get("title"));
                System.out.println("   Reviews: " + item.get("reviews"));
                System.out.println("   Image URL: " + item.get("image"));
            }
            System.out.println("--------------------------------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @AfterTest
    public void endTest() {
        sw.closeBrowser();
    }
}
