package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Covers both "ACCOUNT CREATED!" and "ACCOUNT DELETED!" confirmation screens. */
public class AccountStatusPage extends BasePage {

    private static final By CREATED = By.cssSelector("h2[data-qa='account-created']");
    private static final By DELETED = By.cssSelector("h2[data-qa='account-deleted']");
    private static final By CONTINUE = By.cssSelector("a[data-qa='continue-button']");

    public AccountStatusPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreated() {
        return isVisibleWithin(CREATED, 10) && textOf(CREATED).equals("ACCOUNT CREATED!");
    }

    public boolean isAccountDeleted() {
        return isVisibleWithin(DELETED, 10) && textOf(DELETED).equals("ACCOUNT DELETED!");
    }

    public HomePage clickContinue() {
        click(CONTINUE);
        return new HomePage(driver);
    }
}
