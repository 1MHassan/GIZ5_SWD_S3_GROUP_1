package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private static final By DELIVERY_ADDRESS = By.id("address_delivery");
    private static final By BILLING_ADDRESS = By.id("address_invoice");
    private static final By ORDER_REVIEW = By.id("cart_info");
    private static final By COMMENT = By.cssSelector("textarea[name='message']");
    private static final By PLACE_ORDER = By.cssSelector("a[href='/payment']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public String deliveryAddress() {
        return textOf(DELIVERY_ADDRESS);
    }

    public String billingAddress() {
        return textOf(BILLING_ADDRESS);
    }

    public boolean isOrderReviewVisible() {
        return isVisibleWithin(ORDER_REVIEW, 8);
    }

    public CheckoutPage addComment(String comment) {
        type(COMMENT, comment);
        return this;
    }

    public PaymentPage placeOrder() {
        click(PLACE_ORDER);
        return new PaymentPage(driver);
    }
}
