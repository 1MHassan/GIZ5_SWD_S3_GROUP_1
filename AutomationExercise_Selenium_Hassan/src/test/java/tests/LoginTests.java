package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginSignupPage;
import utils.DataFactory;
import utils.UserData;

public class LoginTests extends BaseTest {

    @DataProvider(name = "unknownUsers")
    public Object[][] unknownUsers() {
        return new Object[][]{
                {DataFactory.randomEmail(), "WrongPass1"},
                {DataFactory.randomEmail(), "123456"}
        };
    }

    @Test(description = "Valid credentials log the user in")
    public void loginWithValidCredentials() {
        UserData user = DataFactory.newUser();
        LoginSignupPage loginPage = registerViaUi(user).nav().logout();
        Assert.assertTrue(loginPage.isLoginHeadingVisible(), "'Login to your account' should be visible");

        HomePage home = loginPage.login(user.email(), user.password());
        Assert.assertTrue(home.nav().isLoggedIn());
        Assert.assertEquals(home.nav().loggedInUserName(), user.name());

        deleteAccountViaUi();
    }

    @Test(dataProvider = "unknownUsers", description = "Unknown users cannot log in")
    public void loginWithUnknownUserShowsError(String email, String password) {
        LoginSignupPage loginPage = new HomePage(driver()).nav().goToLogin();
        loginPage.loginExpectingError(email, password);
        Assert.assertEquals(loginPage.loginError(), "Your email or password is incorrect!");
    }

    @Test(description = "Right email with wrong password is rejected")
    public void loginWithWrongPasswordShowsError() {
        UserData user = DataFactory.newUser();
        LoginSignupPage loginPage = registerViaUi(user).nav().logout();

        loginPage.loginExpectingError(user.email(), "definitely-wrong");
        Assert.assertEquals(loginPage.loginError(), "Your email or password is incorrect!");

        // cleanup
        loginPage.login(user.email(), user.password());
        deleteAccountViaUi();
    }

    @Test(description = "Logout sends the user back to the login page")
    public void logoutRedirectsToLoginPage() {
        UserData user = DataFactory.newUser();
        LoginSignupPage loginPage = registerViaUi(user).nav().logout();

        Assert.assertTrue(loginPage.currentUrl().contains("/login"), "Should be on /login after logout");
        Assert.assertTrue(loginPage.isLoginHeadingVisible());

        // cleanup
        loginPage.login(user.email(), user.password());
        deleteAccountViaUi();
    }
}
