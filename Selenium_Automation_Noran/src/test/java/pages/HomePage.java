package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    By signupLoginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
    By loggedInAs = By.xpath("//a[contains(.,'Logged in as')]");
    By logoutLink = By.cssSelector("a[href='/logout']");
    By productsLink = By.cssSelector("a[href='/products']");
    String expectedLoggedInText = "Logged in as Noran";

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private void safeClick(By locator) {
        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(12))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});" +
                        "document.querySelectorAll('iframe[id^=\"aswift_\"], .adsbygoogle').forEach(el => el.style.display='none');",
                element
        );
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6))
                    .until(ExpectedConditions.elementToBeClickable(element))
                    .click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public SignupLoginPage goToSignupLoginPage() {
        safeClick(signupLoginLink);
        return new SignupLoginPage(driver);
    }

    public ProductsPage goToProductsPage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(productsLink)))
                .click();
        return new ProductsPage(driver);
    }

    public String getActualLoggedInText() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(loggedInAs))
                .getText();
    }

    public String getExpectedLoggedInText() {
        return expectedLoggedInText;
    }

    public SignupLoginPage clickLogout() {
        safeClick(logoutLink);
        return new SignupLoginPage(driver);
    }

    public boolean isLoginButtonDisplayed() {
        return !driver.findElements(signupLoginLink).isEmpty();
    }
}