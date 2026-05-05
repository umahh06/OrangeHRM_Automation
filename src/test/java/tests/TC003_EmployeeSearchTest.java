package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

import java.time.Duration;
import java.util.List;

public class TC003_EmployeeSearchTest extends BaseTest {

    WebDriverWait wait;

    @BeforeMethod
    public void loginAndGoToPIM() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        LoginPage loginPage         = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.navigateTo(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        try { Thread.sleep(3000); } catch (Exception e) {}

        dashboardPage.goToPIM();

        try { Thread.sleep(3000); } catch (Exception e) {}
    }

    // TC011: Search Employee by Name
    @Test(priority = 1, description = "Search employee by first name")
    public void searchEmployeeByNameTest() throws InterruptedException {
        // Get all input fields and use the first visible one (Employee Name)
        List<WebElement> inputs = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector(".oxd-input:not([type='hidden'])")));

        WebElement nameInput = null;
        for (WebElement input : inputs) {
            if (input.isDisplayed()) {
                nameInput = input;
                break;
            }
        }

        Assert.assertNotNull(nameInput, "Search input should be visible");
        nameInput.clear();
        nameInput.sendKeys("Admin");

        Thread.sleep(1000);

        // Click Search button
        WebElement searchBtn = driver.findElement(
                By.cssSelector("button[type='submit']"));
        searchBtn.click();

        Thread.sleep(3000);

        // Verify results table is visible
        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-table")));

        Assert.assertTrue(table.isDisplayed(), "Results table should be visible");
        System.out.println("✅ TC011 PASSED - Employee search completed successfully");
    }

    // TC012: Employee List Displayed
    @Test(priority = 2, description = "Verify employee list table is displayed")
    public void employeeListDisplayedTest() {
        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-table")));

        Assert.assertTrue(table.isDisplayed(), "Employee table should be visible");
        System.out.println("✅ TC012 PASSED - Employee list table is displayed");
    }

    // TC013: Search No Results — FIXED
    @Test(priority = 3, description = "Search with a name that gives no results")
    public void searchNoResultsTest() throws InterruptedException {
        List<WebElement> inputs = driver.findElements(
                By.cssSelector(".oxd-input:not([type='hidden'])"));

        WebElement nameInput = null;
        for (WebElement input : inputs) {
            if (input.isDisplayed()) {
                nameInput = input;
                break;
            }
        }

        Assert.assertNotNull(nameInput, "Search input should be visible");
        nameInput.clear();
        nameInput.sendKeys("XYZABC123NOTFOUND");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(3000);

        // OrangeHRM shows "No Records Found" — check page source
        String pageSource = driver.getPageSource();

        // Also check record count text
        boolean noRecords = pageSource.contains("No Records Found")
                         || pageSource.contains("(0)")
                         || pageSource.contains("0 Record");

        // If still not found, check that table rows = 0
        if (!noRecords) {
            List<WebElement> rows = driver.findElements(
                    By.cssSelector(".oxd-table-body .oxd-table-row"));
            noRecords = (rows.size() == 0);
        }

        Assert.assertTrue(noRecords,
                "Should show no results for unknown employee name");
        System.out.println("✅ TC013 PASSED - No results shown for unknown employee");
    }

    // TC014: Reset Button — FIXED
    @Test(priority = 4, description = "Verify Reset button clears search fields")
    public void searchResetButtonTest() throws InterruptedException {
        List<WebElement> inputs = driver.findElements(
                By.cssSelector(".oxd-input:not([type='hidden'])"));

        WebElement nameInput = null;
        for (WebElement input : inputs) {
            if (input.isDisplayed()) {
                nameInput = input;
                break;
            }
        }

        Assert.assertNotNull(nameInput, "Search input should be visible");
        nameInput.clear();
        nameInput.sendKeys("TestEmployee");

        Thread.sleep(1000);

        // OrangeHRM uses a button with type=reset OR a span with text "Reset"
        try {
            WebElement resetBtn = driver.findElement(
                    By.xpath("//button[normalize-space()='Reset']"));
            resetBtn.click();
        } catch (Exception e) {
            // fallback: try type=reset
            WebElement resetBtn = driver.findElement(
                    By.cssSelector("button[type='reset']"));
            resetBtn.click();
        }

        Thread.sleep(2000);

        // After reset, the input should be cleared
        // Re-fetch the input after reset
        List<WebElement> freshInputs = driver.findElements(
                By.cssSelector(".oxd-input:not([type='hidden'])"));

        WebElement freshInput = null;
        for (WebElement input : freshInputs) {
            if (input.isDisplayed()) {
                freshInput = input;
                break;
            }
        }

        String fieldValue = freshInput.getAttribute("value");
        Assert.assertEquals(fieldValue, "",
                "Search field should be empty after clicking Reset");

        System.out.println("✅ TC014 PASSED - Reset button cleared the search field");
    }
}