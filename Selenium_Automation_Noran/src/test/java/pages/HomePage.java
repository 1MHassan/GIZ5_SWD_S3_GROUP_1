package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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
        driver.findElement(productsLink).click();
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
