package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.UserData;

public class SignupDetailsPage extends BasePage {

    private static final By HEADING = By.cssSelector("h2.title b");
    private static final By TITLE_MR = By.id("id_gender1");
    private static final By PASSWORD = By.id("password");
    private static final By DAYS = By.id("days");
    private static final By MONTHS = By.id("months");
    private static final By YEARS = By.id("years");
    private static final By NEWSLETTER = By.id("newsletter");
    private static final By SPECIAL_OFFERS = By.id("optin");
    private static final By FIRST_NAME = By.id("first_name");
    private static final By LAST_NAME = By.id("last_name");
    private static final By COMPANY = By.id("company");
    private static final By ADDRESS1 = By.id("address1");
    private static final By ADDRESS2 = By.id("address2");
    private static final By COUNTRY = By.id("country");
    private static final By STATE = By.id("state");
    private static final By CITY = By.id("city");
    private static final By ZIPCODE = By.id("zipcode");
    private static final By MOBILE = By.id("mobile_number");
    private static final By CREATE_ACCOUNT = By.cssSelector("button[data-qa='create-account']");

    public SignupDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isEnterInfoHeadingVisible() {
        return isVisibleWithin(HEADING, 8) && textOf(HEADING).equals("ENTER ACCOUNT INFORMATION");
    }

    public SignupDetailsPage fillAccountInfo(UserData user) {
        click(TITLE_MR);
        type(PASSWORD, user.password());
        selectByValue(DAYS, "10");
        selectByVisibleText(MONTHS, "May");
        selectByValue(YEARS, "1998");
        click(NEWSLETTER);
        click(SPECIAL_OFFERS);
        type(FIRST_NAME, user.firstName());
        type(LAST_NAME, user.lastName());
        type(COMPANY, user.company());
        type(ADDRESS1, user.address1());
        type(ADDRESS2, user.address2());
        selectByVisibleText(COUNTRY, user.country());
        type(STATE, user.state());
        type(CITY, user.city());
        type(ZIPCODE, user.zipcode());
        type(MOBILE, user.mobile());
        return this;
    }

    public AccountStatusPage createAccount() {
        click(CREATE_ACCOUNT);
        return new AccountStatusPage(driver);
    }
}
