package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By dashboardHeader = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private By userDropdown    = By.cssSelector(".oxd-userdropdown-tab");
    private By logoutOption    = By.linkText("Logout");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public boolean isDashboardDisplayed() {
        try {
            return wait.until(ExpectedConditions
                    .visibilityOfElementLocated(dashboardHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getDashboardTitle() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(dashboardHeader)).getText();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutOption)).click();
    }

    // FIXED — using xpath instead of linkText for PIM
    public void goToPIM() {
        WebElement pim = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='PIM']")));
        pim.click();
    }

    public void goToLeave() {
        WebElement leave = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Leave']")));
        leave.click();
    }

    public void goToAdmin() {
        WebElement admin = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Admin']")));
        admin.click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}