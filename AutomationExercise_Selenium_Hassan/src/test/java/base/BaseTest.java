package base;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.AccountStatusPage;
import pages.HomePage;
import utils.ConfigReader;
import utils.DriverManager;
import utils.UserData;

public abstract class BaseTest {

    protected WebDriver driver() {
        return DriverManager.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.start();
        new HomePage(driver()).open(ConfigReader.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quit();
    }

    // ---------- reusable flows (used to prepare / clean up test data) ----------

    /** Registers the user through the UI and returns the home page (user is logged in). */
    protected HomePage registerViaUi(UserData user) {
        return new HomePage(driver())
                .nav().goToLogin()
                .signup(user.name(), user.email())
                .fillAccountInfo(user)
                .createAccount()
                .clickContinue();
    }

    /** Deletes the currently logged-in account (cleanup). */
    protected void deleteAccountViaUi() {
        AccountStatusPage deleted = new HomePage(driver()).nav().deleteAccount();
        Assert.assertTrue(deleted.isAccountDeleted(), "Account should be deleted");
        deleted.clickContinue();
    }
}
