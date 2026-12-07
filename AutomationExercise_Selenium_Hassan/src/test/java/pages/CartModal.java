package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** The popup that appears after "Add to cart". */
public class CartModal extends BasePage {

    private static final By MODAL = By.id("cartModal");
    private static final By CONTINUE = By.cssSelector("#cartModal button.close-modal");
    private static final By VIEW_CART = By.cssSelector("#cartModal a[href='/view_cart']");

    public CartModal(WebDriver driver) {
        super(driver);
    }

    public boolean isVisible() {
        return isVisibleWithin(MODAL, 8);
    }

    public void continueShopping() {
        click(CONTINUE);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(MODAL));
    }

    public CartPage viewCart() {
        click(VIEW_CART);
        return new CartPage(driver);
    }
}
