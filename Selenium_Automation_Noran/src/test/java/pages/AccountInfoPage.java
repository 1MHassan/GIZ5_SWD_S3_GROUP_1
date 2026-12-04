package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AccountInfoPage {

    WebDriver driver;
    By titleMrs = By.id("id_gender2");
    By password = By.id("password");
    By days = By.id("days");
    By months = By.id("months");
    By years = By.id("years");
    By newsletter = By.id("newsletter");
    By specialOffers = By.id("optin");
    By firstName = By.id("first_name");
    By lastName = By.id("last_name");
    By company = By.id("company");
    By address1 = By.id("address1");
    By address2 = By.id("address2");
    By country = By.id("country");
    By state = By.id("state");
    By city = By.id("city");
    By zipcode = By.id("zipcode");
    By mobileNumber = By.id("mobile_number");
    By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public AccountInfoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectTitleMrs() {
        driver.findElement(titleMrs).click();
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void selectDateOfBirth(String day, String month, String year) {
        new Select(driver.findElement(days)).selectByVisibleText(day);
        new Select(driver.findElement(months)).selectByVisibleText(month);
        new Select(driver.findElement(years)).selectByVisibleText(year);
    }

    public void checkNewsletter() {
        driver.findElement(newsletter).click();
    }

    public void checkSpecialOffers() {
        driver.findElement(specialOffers).click();
    }

    public void fillAddressInformation(String first, String last, String companyName, String addr1,
                                       String addr2, String countryName, String stateName,
                                       String cityName, String zip, String mobile) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(company).sendKeys(companyName);
        driver.findElement(address1).sendKeys(addr1);
        driver.findElement(address2).sendKeys(addr2);
        new Select(driver.findElement(country)).selectByVisibleText(countryName);
        driver.findElement(state).sendKeys(stateName);
        driver.findElement(city).sendKeys(cityName);
        driver.findElement(zipcode).sendKeys(zip);
        driver.findElement(mobileNumber).sendKeys(mobile);
    }

    public AccountCreatedPage clickCreateAccount() {
        driver.findElement(createAccountButton).click();
        return new AccountCreatedPage(driver);
    }
}