package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final By SLIDER = By.id("slider");
    private static final By FEATURED_TITLE = By.cssSelector(".features_items h2.title");
    private static final By CONSENT_BUTTON = By.cssSelector("button.fc-cta-consent");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String url) {
        driver.get(url);
        acceptConsentIfPresent();
        return this;
    }

    public HomePage acceptConsentIfPresent() {
        if (isVisibleWithin(CONSENT_BUTTON, 3)) {
            click(CONSENT_BUTTON);
        }
        return this;
    }

    public boolean isLoaded() {
        return isDisplayed(SLIDER);
    }

    public String featuredItemsTitle() {
        return textOf(FEATURED_TITLE);
    }
}
