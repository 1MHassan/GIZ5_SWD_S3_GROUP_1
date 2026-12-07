package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactUsPage extends BasePage {

    private static final By HEADING = By.cssSelector(".contact-form h2.title");
    private static final By NAME = By.cssSelector("input[data-qa='name']");
    private static final By EMAIL = By.cssSelector("input[data-qa='email']");
    private static final By SUBJECT = By.cssSelector("input[data-qa='subject']");
    private static final By MESSAGE = By.cssSelector("textarea[data-qa='message']");
    private static final By UPLOAD = By.name("upload_file");
    private static final By SUBMIT = By.cssSelector("input[data-qa='submit-button']");
    private static final By SUCCESS = By.cssSelector(".status.alert-success");
    private static final By HOME_BUTTON = By.cssSelector("#form-section a.btn-success");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return textOf(HEADING);
    }

    public ContactUsPage submitForm(String name, String email, String subject, String message, String filePath) {
        type(NAME, name);
        type(EMAIL, email);
        type(SUBJECT, subject);
        type(MESSAGE, message);
        find(UPLOAD).sendKeys(filePath);
        click(SUBMIT);
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        return this;
    }

    public boolean isSuccessVisible() {
        return isVisibleWithin(SUCCESS, 10);
    }

    public String successMessage() {
        return textOf(SUCCESS);
    }

    public HomePage clickHome() {
        click(HOME_BUTTON);
        return new HomePage(driver);
    }
}
