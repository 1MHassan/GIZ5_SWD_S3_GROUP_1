package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

    public SignupLoginPage goToSignupLoginPage() {
        driver.findElement(signupLoginLink).click();
        return new SignupLoginPage(driver);
    }
    public ProductsPage goToProductsPage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(productsLink)))
                .click();
        return new ProductsPage(driver);
    }



    public String getActualLoggedInText() {
        return driver.findElement(loggedInAs).getText();
    }

    public String getExpectedLoggedInText() {
        return expectedLoggedInText;
    }

    public SignupLoginPage clickLogout() {
        driver.findElement(logoutLink).click();
        return new SignupLoginPage(driver);
    }

    public boolean isLoginButtonDisplayed() {
        return !driver.findElements(signupLoginLink).isEmpty();
    }
}
