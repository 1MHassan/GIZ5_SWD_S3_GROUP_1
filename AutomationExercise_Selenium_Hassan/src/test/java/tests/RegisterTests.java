package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountStatusPage;
import pages.HomePage;
import pages.LoginSignupPage;
import pages.SignupDetailsPage;
import utils.DataFactory;
import utils.UserData;

public class RegisterTests extends BaseTest {

    @Test(description = "Register a new user, verify login state, then delete the account")
    public void registerNewUserThenDeleteAccount() {
        UserData user = DataFactory.newUser();

        Assert.assertTrue(new HomePage(driver()).isLoaded(), "Home page should be visible");

        LoginSignupPage loginPage = new HomePage(driver()).nav().goToLogin();
        Assert.assertTrue(loginPage.isSignupHeadingVisible(), "'New User Signup!' should be visible");

        SignupDetailsPage details = loginPage.signup(user.name(), user.email());
        Assert.assertTrue(details.isEnterInfoHeadingVisible(), "'ENTER ACCOUNT INFORMATION' should be visible");

        AccountStatusPage created = details.fillAccountInfo(user).createAccount();
        Assert.assertTrue(created.isAccountCreated(), "'ACCOUNT CREATED!' should be visible");

        HomePage home = created.clickContinue();
        Assert.assertTrue(home.nav().isLoggedIn(), "User should be logged in");
        Assert.assertEquals(home.nav().loggedInUserName(), user.name());

        deleteAccountViaUi();
    }

    @Test(description = "Signup with an email that already exists shows an error")
    public void registerWithExistingEmailShowsError() {
        UserData user = DataFactory.newUser();
        HomePage home = registerViaUi(user);
        LoginSignupPage loginPage = home.nav().logout();

        loginPage.signupExpectingError("another_" + user.name(), user.email());
        Assert.assertEquals(loginPage.signupError(), "Email Address already exist!");

        // cleanup
        loginPage.login(user.email(), user.password());
        deleteAccountViaUi();
    }
}
