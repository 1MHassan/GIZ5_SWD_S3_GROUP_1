package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class CartPage extends BasePage {

    private static final By CART_TABLE = By.id("cart_info_table");
    private static final By ROWS = By.cssSelector("#cart_info_table tbody tr");
    private static final By PRODUCT_NAMES = By.cssSelector("#cart_info_table .cart_description h4 a");
    private static final By EMPTY_CART = By.id("empty_cart");
    private static final By PROCEED = By.cssSelector("a.check_out");
    private static final By MODAL_REGISTER_LOGIN = By.cssSelector("#checkoutModal a[href='/login']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isVisibleWithin(CART_TABLE, 10) || isDisplayed(EMPTY_CART);
    }

    public int rowCount() {
        return findAll(ROWS).size();
    }

    public List<String> productNames() {
        return findAll(PRODUCT_NAMES).stream().map(e -> e.getText().trim()).toList();
    }

    private static int toNumber(String money) {
        return Integer.parseInt(money.replaceAll("\\D", ""));
    }

    public int priceOf(int productId) {
        return toNumber(textOf(By.cssSelector("#product-" + productId + " .cart_price p")));
    }

    public int quantityOf(int productId) {
        return Integer.parseInt(textOf(By.cssSelector("#product-" + productId + " .cart_quantity button")));
    }

    public int totalOf(int productId) {
        return toNumber(textOf(By.cssSelector("#product-" + productId + " .cart_total_price")));
    }

    public CartPage remove(int productId) {
        click(By.cssSelector("a.cart_quantity_delete[data-product-id='" + productId + "']"));
        return this;
    }

    public boolean isEmpty() {
        return isVisibleWithin(EMPTY_CART, 8);
    }

    public CartPage clickProceedToCheckout() {
        click(PROCEED);
        return this;
    }

    public CheckoutPage proceedToCheckout() {
        clickProceedToCheckout();
        return new CheckoutPage(driver);
    }

    public boolean isCheckoutModalVisible() {
        return isVisibleWithin(MODAL_REGISTER_LOGIN, 8);
    }

    public LoginSignupPage registerLoginFromModal() {
        click(MODAL_REGISTER_LOGIN);
        return new LoginSignupPage(driver);
    }
}
