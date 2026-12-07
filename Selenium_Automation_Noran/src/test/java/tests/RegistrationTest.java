package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    private String uniqueEmail() {
        return "noran_" + System.currentTimeMillis() + "@test.com";
    }

    // TC_REG_01 - Register with all fields
    @Test(priority = 1)
    public void TC_Reg01() {
        signupLoginPage = homePage.goToSignupLoginPage();
        accountInfoPage = signupLoginPage.signup("Noran", uniqueEmail());

        accountInfoPage.selectTitleMrs();
        accountInfoPage.enterPassword("Pass123!");
        accountInfoPage.selectDateOfBirth("15", "May", "1998");
        accountInfoPage.checkNewsletter();
        accountInfoPage.checkSpecialOffers();
        accountInfoPage.fillAddressInformation("Noran", "Mustafa", "Tech Co", "123 Main Street",
                "Suite 4", "Canada", "Ontario", "Toronto", "12345", "01000000000");
        accountCreatedPage = accountInfoPage.clickCreateAccount();

        Assert.assertTrue(accountCreatedPage.isAccountCreatedDisplayed(), "ACCOUNT CREATED! page is not displayed");
        Assert.assertTrue(accountCreatedPage.getActualTitle().equalsIgnoreCase(accountCreatedPage.getExpectedTitle()));

        homePage = accountCreatedPage.clickContinue();
        Assert.assertTrue(homePage.getActualLoggedInText().contains(homePage.getExpectedLoggedInText()));
    }

    // TC_REG_07 - Invalid Characters In Zipcode And Mobile
    @Test(priority = 2)
    public void TC_Reg07() {
        signupLoginPage = homePage.goToSignupLoginPage();
        accountInfoPage = signupLoginPage.signup("Noran", uniqueEmail());

        accountInfoPage.enterPassword("Pass123!");
        accountInfoPage.fillAddressInformation("Noran", "Mustafa", "", "123 Main Street",
                "", "India", "Giza", "October", "XYZ", "+abc!@#");
        accountCreatedPage = accountInfoPage.clickCreateAccount();

        Assert.assertFalse(accountCreatedPage.isAccountCreatedDisplayed(),
                "BUG_REG_001: account was created with non-numeric Zipcode and Mobile Number");
    }
}