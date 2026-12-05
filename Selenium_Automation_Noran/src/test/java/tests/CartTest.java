package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    ProductsPage productsPage;

    // TC_CART_003 - Confirmation message is displayed when clicking Add to cart (Pass)
    @Test(priority = 1)
    public void TC_CART_003_ConfirmationMessageAfterAddToCart() {
        signupLoginPage = homePage.goToSignupLoginPage();
        signupLoginPage.enterEmail("loka11mahmoud@gmail.com");
        signupLoginPage.enterPassword("malak.m.zain");
        homePage = signupLoginPage.clickOnLogin();

        productsPage = homePage.goToProductsPage();
        productsPage.clickAddToCart();

        Assert.assertEquals(productsPage.getActualMessage(), productsPage.getExpectedMessage());
    }

    // TC_CART_006 - Add to cart button changes to Remove from cart (Fail)
    @Test(priority = 2)
    public void TC_CART_006_AddToCartButtonChangesToRemoveFromCart() {
        signupLoginPage = homePage.goToSignupLoginPage();
        signupLoginPage.enterEmail("loka11mahmoud@gmail.com");
        signupLoginPage.enterPassword("malak.m.zain");
        homePage = signupLoginPage.clickOnLogin();

        productsPage = homePage.goToProductsPage();
        productsPage.clickAddToCart();
        productsPage = productsPage.clickContinueShopping();

        Assert.assertEquals(productsPage.getActualButtonText(), productsPage.getExpectedButtonText(),
                "Bug TC_CART_006: Add to cart button is not changed to Remove from cart after adding the product!");
    }
}