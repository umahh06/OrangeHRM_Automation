package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

import java.time.Duration;

public class TC001_LoginTest extends BaseTest {

    // TC001: Valid Login
    @Test(priority = 1, description = "Verify user can login with valid credentials")
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.navigateTo(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard should be displayed after valid login");

        System.out.println("✅ TC001 PASSED - Valid Login Successful");
    }

    // TC002: Invalid Login
    @Test(priority = 2, description = "Verify error message with wrong password")
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.navigateTo(BASE_URL);
        loginPage.login("Admin", "wrongpassword123");

        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Invalid credentials"),
                "Error message should say Invalid credentials");

        System.out.println("✅ TC002 PASSED - Error message shown for invalid login");
    }

    // TC003: Empty Fields — FIXED
    @Test(priority = 3, description = "Verify validation when username and password are empty")
    public void emptyFieldsLoginTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get(BASE_URL);

        // Wait for login button to appear first
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']")));
        loginBtn.click();

        try { Thread.sleep(2000); } catch (Exception e) {}

        // Check for "Required" validation message
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Required"),
                "Should show Required validation when fields are empty");

        System.out.println("✅ TC003 PASSED - Empty field validation working");
    }

    // TC004: Forgot Password — FIXED
    @Test(priority = 4, description = "Verify Forgot Password link navigates correctly")
    public void forgotPasswordTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get(BASE_URL);

        // Wait for page to load fully
        try { Thread.sleep(3000); } catch (Exception e) {}

        // Try multiple possible locators for Forgot Password link
        WebElement forgotLink = null;
        try {
            forgotLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//p[contains(text(),'Forgot')]")));
        } catch (Exception e1) {
            try {
                forgotLink = driver.findElement(By.xpath("//*[contains(text(),'Forgot')]"));
            } catch (Exception e2) {
                forgotLink = driver.findElement(By.cssSelector(".orangehrm-login-forgot"));
            }
        }

        forgotLink.click();
        try { Thread.sleep(2000); } catch (Exception e) {}

        String currentUrl = driver.getCurrentUrl();
        boolean navigated = !currentUrl.equals(BASE_URL + "/")
                         && !currentUrl.equals(BASE_URL);

        Assert.assertTrue(navigated || driver.getPageSource().contains("Reset"),
                "Should navigate to forgot password page");

        System.out.println("✅ TC004 PASSED - Forgot Password navigation working");
    }

    // TC005: Logout
    @Test(priority = 5, description = "Verify user can logout successfully")
    public void logoutTest() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.navigateTo(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        try { Thread.sleep(4000); } catch (Exception e) {}

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Must be logged in first");

        dashboardPage.logout();

        try { Thread.sleep(3000); } catch (Exception e) {}

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Should be back on login page after logout");

        System.out.println("✅ TC005 PASSED - Logout successful");
    }
}