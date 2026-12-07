package base;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.FooterComponent;
import pages.NavBar;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private static final String REMOVE_ADS_JS =
            "document.querySelectorAll(\"iframe[id^='aswift_'], ins.adsbygoogle, .adsbygoogle, #ad_position_box, #dismiss-button\")"
                    + ".forEach(function(e){ e.remove(); });";

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------- shared components ----------
    public NavBar nav() {
        return new NavBar(driver);
    }

    public FooterComponent footer() {
        return new FooterComponent(driver);
    }

    // ---------- finders / waits ----------
    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isVisibleWithin(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            List<WebElement> found = driver.findElements(locator);
            return !found.isEmpty() && found.get(0).isDisplayed();
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    // ---------- actions ----------
    protected void removeAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(REMOVE_ADS_JS);
        } catch (WebDriverException ignored) {
            // page may be navigating - safe to ignore
        }
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    protected void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void jsClick(By locator) {
        removeAds();
        jsClick(find(locator));
    }

    protected void click(By locator) {
        removeAds();
        WebElement element = find(locator);
        scrollIntoView(element);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(locator))
                    .click();
        } catch (ElementClickInterceptedException | TimeoutException | StaleElementReferenceException e) {
            jsClick(find(locator));
        }
    }

    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        scrollIntoView(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(find(locator)).selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        new Select(find(locator)).selectByValue(value);
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
