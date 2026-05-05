package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * LoginPage.java  ─ Page Object Model for Login page
 * ─────────────────────────────────────────────────────────
 * Contains all locators + actions for the login page.
 * Tests call these methods instead of writing Selenium code directly.
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Locators (what we use to find elements on the page) ──
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton   = By.cssSelector("button[type='submit']");
    private By errorMessage  = By.cssSelector(".oxd-alert-content-text");
    private By forgotPasswordLink = By.cssSelector(".orangehrm-login-forgot p");

    // ── Constructor ──
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ── Actions ──

    /** Navigate to the login page */
    public void navigateTo(String url) {
        driver.get(url);
    }

    /** Type into username field */
    public void enterUsername(String username) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        field.clear();
        field.sendKeys(username);
    }

    /** Type into password field */
    public void enterPassword(String password) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        field.clear();
        field.sendKeys(password);
    }

    /** Click the Login button */
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    /** Full login action in one method */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /** Get the error message text shown on invalid login */
    public String getErrorMessage() {
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        return msg.getText();
    }

    /** Click Forgot Password link */
    public void clickForgotPassword() {
        driver.findElement(forgotPasswordLink).click();
    }

    /** Check if login page is displayed */
    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).isDisplayed();
    }
}