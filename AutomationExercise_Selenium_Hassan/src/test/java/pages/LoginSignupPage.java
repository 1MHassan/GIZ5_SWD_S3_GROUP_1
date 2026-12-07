package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginSignupPage extends BasePage {

    private static final By SIGNUP_HEADING = By.cssSelector(".signup-form h2");
    private static final By SIGNUP_NAME = By.cssSelector("input[data-qa='signup-name']");
    private static final By SIGNUP_EMAIL = By.cssSelector("input[data-qa='signup-email']");
    private static final By SIGNUP_BUTTON = By.cssSelector("button[data-qa='signup-button']");
    private static final By SIGNUP_ERROR = By.cssSelector(".signup-form p");

    private static final By LOGIN_HEADING = By.cssSelector(".login-form h2");
    private static final By LOGIN_EMAIL = By.cssSelector("input[data-qa='login-email']");
    private static final By LOGIN_PASSWORD = By.cssSelector("input[data-qa='login-password']");
    private static final By LOGIN_BUTTON = By.cssSelector("button[data-qa='login-button']");
    private static final By LOGIN_ERROR = By.cssSelector(".login-form p");

    public LoginSignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSignupHeadingVisible() {
        return isVisibleWithin(SIGNUP_HEADING, 8) && textOf(SIGNUP_HEADING).equals("New User Signup!");
    }

    public boolean isLoginHeadingVisible() {
        return isVisibleWithin(LOGIN_HEADING, 8) && textOf(LOGIN_HEADING).equals("Login to your account");
    }

    // ----- signup -----
    private void submitSignup(String name, String email) {
        type(SIGNUP_NAME, name);
        type(SIGNUP_EMAIL, email);
        click(SIGNUP_BUTTON);
    }

    public SignupDetailsPage signup(String name, String email) {
        submitSignup(name, email);
        return new SignupDetailsPage(driver);
    }

    public LoginSignupPage signupExpectingError(String name, String email) {
        submitSignup(name, email);
        return this;
    }

    public String signupError() {
        return textOf(SIGNUP_ERROR);
    }

    // ----- login -----
    private void submitLogin(String email, String password) {
        type(LOGIN_EMAIL, email);
        type(LOGIN_PASSWORD, password);
        click(LOGIN_BUTTON);
    }

    public HomePage login(String email, String password) {
        submitLogin(email, password);
        return new HomePage(driver);
    }

    public LoginSignupPage loginExpectingError(String email, String password) {
        submitLogin(email, password);
        return this;
    }

    public String loginError() {
        return textOf(LOGIN_ERROR);
    }
}
