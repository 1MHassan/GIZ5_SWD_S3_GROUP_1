package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavBar extends BasePage {

    private static final By HOME = By.cssSelector("ul.navbar-nav a[href='/']");
    private static final By PRODUCTS = By.cssSelector("ul.navbar-nav a[href='/products']");
    private static final By CART = By.cssSelector("ul.navbar-nav a[href='/view_cart']");
    private static final By LOGIN = By.cssSelector("ul.navbar-nav a[href='/login']");
    private static final By LOGOUT = By.cssSelector("ul.navbar-nav a[href='/logout']");
    private static final By DELETE = By.cssSelector("ul.navbar-nav a[href='/delete_account']");
    private static final By CONTACT = By.cssSelector("ul.navbar-nav a[href='/contact_us']");
    private static final By LOGGED_IN_AS = By.xpath("//ul[contains(@class,'navbar-nav')]//a[contains(.,'Logged in as')]");
    private static final By LOGGED_IN_NAME = By.xpath("//ul[contains(@class,'navbar-nav')]//a[contains(.,'Logged in as')]/b");

    public NavBar(WebDriver driver) {
        super(driver);
    }

    public HomePage goHome() {
        click(HOME);
        return new HomePage(driver);
    }

    public ProductsPage goToProducts() {
        click(PRODUCTS);
        return new ProductsPage(driver);
    }

    public CartPage goToCart() {
        click(CART);
        return new CartPage(driver);
    }

    public LoginSignupPage goToLogin() {
        click(LOGIN);
        return new LoginSignupPage(driver);
    }

    public ContactUsPage goToContactUs() {
        click(CONTACT);
        return new ContactUsPage(driver);
    }

    public LoginSignupPage logout() {
        click(LOGOUT);
        return new LoginSignupPage(driver);
    }

    public AccountStatusPage deleteAccount() {
        click(DELETE);
        return new AccountStatusPage(driver);
    }

    public boolean isLoggedIn() {
        return isVisibleWithin(LOGGED_IN_AS, 5);
    }

    public String loggedInUserName() {
        return textOf(LOGGED_IN_NAME);
    }
}
