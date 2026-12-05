package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupLoginPage {

    WebDriver driver;

    By signupName = By.cssSelector("input[data-qa='signup-name']");
    By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    By signupButton = By.cssSelector("button[data-qa='signup-button']");

    By loginEmail = By.cssSelector("input[data-qa='login-email']");
    By loginPassword = By.cssSelector("input[data-qa='login-password']");
    By loginButton = By.cssSelector("button[data-qa='login-button']");

    public SignupLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public AccountInfoPage signup(String name, String email) {
        driver.findElement(signupName).sendKeys(name);
        driver.findElement(signupEmail).sendKeys(email);
        driver.findElement(signupButton).click();
        return new AccountInfoPage(driver);
    }

    public void enterEmail(String email) {
        driver.findElement(loginEmail).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(loginPassword).sendKeys(password);
    }

    public HomePage clickOnLogin() {
        driver.findElement(loginButton).click();
        return new HomePage(driver);
    }
}