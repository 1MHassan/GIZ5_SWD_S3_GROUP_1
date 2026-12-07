package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.FooterComponent;
import pages.HomePage;
import utils.DataFactory;

public class SubscriptionTests extends BaseTest {

    @Test(description = "Subscribe from the home page footer")
    public void subscribeFromHomePage() {
        FooterComponent footer = new HomePage(driver()).footer().scrollToFooter();
        Assert.assertEquals(footer.headingText(), "SUBSCRIPTION");

        footer.subscribe(DataFactory.randomEmail());
        Assert.assertTrue(footer.isSuccessVisible(), "Success message expected");
        Assert.assertTrue(footer.successText().contains("successfully subscribed"));
    }

    @Test(description = "Subscribe from the cart page footer")
    public void subscribeFromCartPage() {
        CartPage cart = new HomePage(driver()).nav().goToCart();
        FooterComponent footer = cart.footer();

        footer.subscribe(DataFactory.randomEmail());
        Assert.assertTrue(footer.isSuccessVisible(), "Success message expected");
    }
}
