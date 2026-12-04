package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountCreatedPage {

    WebDriver driver;
    By accountCreatedHeading = By.cssSelector("h2[data-qa='account-created']");
    By continueButton = By.cssSelector("a[data-qa='continue-button']");
    String expectedTitle = "ACCOUNT CREATED!";

    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isAccountCreatedDisplayed() {
        return !driver.findElements(accountCreatedHeading).isEmpty();
    }

    public String getActualTitle() {
        return driver.findElement(accountCreatedHeading).getText();
    }

    public String getExpectedTitle() {
        return expectedTitle;
    }

    public HomePage clickContinue() {
        driver.findElement(continueButton).click();

        // the site sometimes shows an ad
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> !d.getCurrentUrl().endsWith("account_created"));
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/");
        }
        return new HomePage(driver);
    }
}