package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginSignupPage;
import pages.PaymentPage;
import utils.DataFactory;
import utils.UserData;

public class CheckoutTests extends BaseTest {

    private static final String CARD_NAME = "QA Tester";
    private static final String CARD_NUMBER = "4111111111111111";
    private static final String CARD_CVC = "311";
    private static final String CARD_MONTH = "12";
    private static final String CARD_YEAR = "2030";

    @Test(description = "A guest is asked to register/login when checking out")
    public void guestIsAskedToLoginAtCheckout() {
        CartPage cart = new HomePage(driver()).nav().goToProducts().addToCartById(1).viewCart();
        cart.clickProceedToCheckout();

        Assert.assertTrue(cart.isCheckoutModalVisible(), "Checkout modal with Register / Login link expected");
        LoginSignupPage loginPage = cart.registerLoginFromModal();
        Assert.assertTrue(loginPage.currentUrl().contains("/login"));
    }

    @Test(description = "Register during checkout, verify address, place the order, delete account")
    public void registerDuringCheckoutAndPlaceOrder() {
        UserData user = DataFactory.newUser();

        CartPage cart = new HomePage(driver()).nav().goToProducts().addToCartById(1).viewCart();
        cart.clickProceedToCheckout();
        LoginSignupPage loginPage = cart.registerLoginFromModal();

        HomePage home = loginPage.signup(user.name(), user.email())
                .fillAccountInfo(user)
                .createAccount()
                .clickContinue();
        Assert.assertEquals(home.nav().loggedInUserName(), user.name());

        CheckoutPage checkout = home.nav().goToCart().proceedToCheckout();
        Assert.assertTrue(checkout.isOrderReviewVisible(), "Order review should be visible");
        Assert.assertTrue(checkout.deliveryAddress().contains(user.address1()), "Delivery address mismatch");

        PaymentPage payment = checkout.addComment("Please deliver after 5 PM").placeOrder();
        payment.pay(CARD_NAME, CARD_NUMBER, CARD_CVC, CARD_MONTH, CARD_YEAR);

        Assert.assertTrue(payment.isOrderPlaced(), "'ORDER PLACED!' should be visible");
        Assert.assertTrue(payment.confirmationMessage().contains("Congratulations"));

        payment.clickContinue();
        deleteAccountViaUi();
    }

    @Test(description = "Existing logged-in user: address on checkout matches registration data")
    public void loggedInUserCheckoutShowsRegistrationAddress() {
        UserData user = DataFactory.newUser();
        HomePage home = registerViaUi(user);

        CheckoutPage checkout = home.nav().goToProducts()
                .addToCartById(2).viewCart()
                .proceedToCheckout();

        String delivery = checkout.deliveryAddress();
        String billing = checkout.billingAddress();
        Assert.assertTrue(delivery.contains(user.firstName()), "First name in delivery address");
        Assert.assertTrue(delivery.contains(user.city()), "City in delivery address");
        Assert.assertTrue(delivery.contains(user.zipcode()), "Zipcode in delivery address");
        Assert.assertTrue(billing.contains(user.address1()), "Address line in billing address");

        PaymentPage payment = checkout.placeOrder()
                .pay(CARD_NAME, CARD_NUMBER, CARD_CVC, CARD_MONTH, CARD_YEAR);
        Assert.assertTrue(payment.isOrderPlaced());

        payment.clickContinue();
        deleteAccountViaUi();
    }
}
