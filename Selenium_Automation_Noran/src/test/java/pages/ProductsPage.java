package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {

    WebDriver driver;
    By addToCartButton = By.cssSelector("div.productinfo a[data-product-id='1']");
    By addedHeading = By.cssSelector("#cartModal h4.modal-title");
    By addedMessage = By.cssSelector("#cartModal div.modal-body p.text-center");
    By continueShoppingButton = By.xpath("//button[text()='Continue Shopping']");
    String expectedMessage = "Added! Your product has been added to cart.";
    String expectedButtonText = "Remove from cart";

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    private void hideAds() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('iframe[id^=\"aswift_\"], .adsbygoogle').forEach(el => el.style.display='none');"
        );
    }

    public void clickAddToCart() {
        WebElement addToCartElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(addToCartButton));

        hideAds();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartElement);

        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(addToCartButton))
                    .click();
        } catch (ElementClickInterceptedException e) {
            hideAds();
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartElement);
        }
    }

    public String getActualMessage() {
        WebElement heading = new WebDriverWait(driver, Duration.ofSeconds(12))
                .until(ExpectedConditions.visibilityOfElementLocated(addedHeading));
        WebElement message = new WebDriverWait(driver, Duration.ofSeconds(12))
                .until(ExpectedConditions.visibilityOfElementLocated(addedMessage));
        return heading.getText() + " " + message.getText();
    }

    public String getExpectedMessage() {
        return expectedMessage;
    }

    public ProductsPage clickContinueShopping() {
        hideAds();
        WebElement continueBtn = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        try {
            continueBtn.click();
        } catch (ElementClickInterceptedException e) {
            hideAds();
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);
        }
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(continueShoppingButton));
        return new ProductsPage(driver);
    }

    public String getActualButtonText() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(addToCartButton))
                .getText();
    }

    public String getExpectedButtonText() {
        return expectedButtonText;
    }
}