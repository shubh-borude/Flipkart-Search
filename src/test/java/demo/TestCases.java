package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void openURL() {
        driver.get("https://www.flipkart.com/");
    }

    // Test Case 1: Go to www.flipkart.com. Search "Washing Machine". Sort by
    // popularity and print the count of items with rating less than or equal to 4
    // stars.
    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Starting Test Case 1");
        boolean status;
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));

        // Search for Washing Machine
        WebElement SearchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder = 'Search for Products, Brands and More']")));
        // wait.until(ExpectedConditions.visibilityOf(SearchBox));
        SearchBox.sendKeys("Washing Machine");
        SearchBox.sendKeys(Keys.ENTER);

        // Sort by Popularity
        WebElement popularity = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Popularity']")));
        popularity.click();

        status = Wrappers.getProductRatings(driver);
        if (status) {
            System.out.println("Ratings fetched successfully");
        } else {
            System.out.println("Failed to fetch ratings");
        }
        System.out.println("Test Case 1 Completed");
    }

    // Test Case 2: Search "iPhone", print the Titles and discount % of items with
    // more than 17% discount
    @Test
    public void testCase02() throws InterruptedException {
        System.out.println("Starting Test Case 2");
        boolean status;
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        // Search for Iphone
        WebElement SearchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder = 'Search for Products, Brands and More']")));
        SearchBox.sendKeys("iPhone");
        SearchBox.sendKeys(Keys.ENTER);

        status = Wrappers.printTittleAndDiscount(driver);
        if (status) {
            System.out.println("Title and Discount fetched successfully");
        } else {
            System.out.println("Failed to fetch Title and Discount");
        }
        System.out.println("Test Case 2 Completed");
    }

    // Test Case 3: Search "Coffee Mug", select 4 stars and above, and print the
    // Title and image URL of the 5 items with highest number of reviews
    @Test
    public void testCase03() throws InterruptedException {
        System.out.println("Starting Test Case 3");
        boolean status;
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        // Search for Coffee Mug
        WebElement SearchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder = 'Search for Products, Brands and More']")));
        SearchBox.sendKeys("Coffee Mug");
        SearchBox.sendKeys(Keys.ENTER);
        
        // Select 4 stars and above
        WebElement fourStarsAndAbove = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'4') and contains(text(),'above')]")));
        fourStarsAndAbove.click();

        status = Wrappers.printTitleAndImageURL(driver);
        if (status) {
            System.out.println("Title and Image URL fetched successfully");
        } else {
            System.out.println("Failed to fetch Title and Image URL");
        }
        System.out.println("Test Case 3 Completed");
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}