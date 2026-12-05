package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void TC_LOG_01_ValidLogin() {
        signupLoginPage = homePage.goToSignupLoginPage();
        signupLoginPage.enterEmail("seiftarekvlogz@gmail.com");
        signupLoginPage.enterPassword("221133");
        homePage = signupLoginPage.clickOnLogin();

        Assert.assertTrue(homePage.getActualLoggedInText().contains("Logged in as"));
    }

    @Test(priority = 2)
    public void TC_LOG_12_VerifySessionNotAccessibleAfterLogoutBack() {
        signupLoginPage = homePage.goToSignupLoginPage();
        signupLoginPage.enterEmail("seiftarekvlogz@gmail.com");
        signupLoginPage.enterPassword("221133");
        homePage = signupLoginPage.clickOnLogin();

        signupLoginPage = homePage.clickLogout();

        driver.navigate().back();

        Assert.assertTrue(homePage.isLoginButtonDisplayed(), "Bug TC_LOG_12: User session is still accessible via browser back button after logout!");
    }
}