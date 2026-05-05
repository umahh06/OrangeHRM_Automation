package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * BaseTest.java
 * ─────────────────────────────────────────────────────────
 * All test classes extend this.
 * Handles: browser open, browser close, screenshot on failure.
 */
public class BaseTest {

    // Shared WebDriver instance
    protected WebDriver driver;

    // OrangeHRM URL and credentials
    protected static final String BASE_URL = "https://opensource-demo.orangehrmlive.com";
    protected static final String USERNAME  = "Admin";
    protected static final String PASSWORD  = "admin123";

    // ── BEFORE each test method: open browser ──────────────
    @BeforeMethod
    public void setUp() {
        // WebDriverManager automatically downloads the correct ChromeDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Run headless if needed (comment out for visible browser)
        // options.addArguments("--headless");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    // ── AFTER each test method: take screenshot on FAIL, close browser ──
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot(result.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    // ── Utility: take a screenshot and save to /screenshots folder ──
    public void takeScreenshot(String testName) {
        try {
            // Create screenshots folder if not exists
            Files.createDirectories(Paths.get("screenshots"));

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName  = "screenshots/" + testName + "_" + timestamp + ".png";

            File src  = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(fileName);
            Files.copy(src.toPath(), dest.toPath());

            System.out.println("Screenshot saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }
}