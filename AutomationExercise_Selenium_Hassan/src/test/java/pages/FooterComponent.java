package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FooterComponent extends BasePage {

    private static final By HEADING = By.cssSelector("footer .single-widget h2");
    private static final By EMAIL = By.id("susbscribe_email"); // typo is on the real site
    private static final By SUBMIT = By.id("subscribe");
    private static final By SUCCESS = By.id("success-subscribe");

    public FooterComponent(WebDriver driver) {
        super(driver);
    }

    public FooterComponent scrollToFooter() {
        scrollToBottom();
        return this;
    }

    public String headingText() {
        return textOf(HEADING);
    }

    public FooterComponent subscribe(String email) {
        scrollToBottom();
        type(EMAIL, email);
        click(SUBMIT);
        return this;
    }

    public boolean isSuccessVisible() {
        return isVisibleWithin(SUCCESS, 8);
    }

    public String successText() {
        return textOf(SUCCESS);
    }
}
