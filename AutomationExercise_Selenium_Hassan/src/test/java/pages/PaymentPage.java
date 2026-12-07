package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {

    private static final By NAME_ON_CARD = By.cssSelector("input[data-qa='name-on-card']");
    private static final By CARD_NUMBER = By.cssSelector("input[data-qa='card-number']");
    private static final By CVC = By.cssSelector("input[data-qa='cvc']");
    private static final By EXPIRY_MONTH = By.cssSelector("input[data-qa='expiry-month']");
    private static final By EXPIRY_YEAR = By.cssSelector("input[data-qa='expiry-year']");
    private static final By PAY_BUTTON = By.cssSelector("button[data-qa='pay-button']");
    private static final By ORDER_PLACED = By.cssSelector("h2[data-qa='order-placed']");
    private static final By CONFIRMATION = By.xpath("//p[contains(.,'Congratulations')]");
    private static final By CONTINUE = By.cssSelector("a[data-qa='continue-button']");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public PaymentPage pay(String nameOnCard, String number, String cvc, String month, String year) {
        type(NAME_ON_CARD, nameOnCard);
        type(CARD_NUMBER, number);
        type(CVC, cvc);
        type(EXPIRY_MONTH, month);
        type(EXPIRY_YEAR, year);
        click(PAY_BUTTON);
        return this;
    }

    public boolean isOrderPlaced() {
        return isVisibleWithin(ORDER_PLACED, 15) && textOf(ORDER_PLACED).equals("ORDER PLACED!");
    }

    public String confirmationMessage() {
        return textOf(CONFIRMATION);
    }

    public HomePage clickContinue() {
        click(CONTINUE);
        return new HomePage(driver);
    }
}
