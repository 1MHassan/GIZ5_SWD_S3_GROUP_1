package pages;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }

    public String getActualMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(addedHeading));
        return driver.findElement(addedHeading).getText() + " " + driver.findElement(addedMessage).getText();
    }

    public String getExpectedMessage() {
        return expectedMessage;
    }

    public ProductsPage clickContinueShopping() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        driver.findElement(continueShoppingButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOfElementLocated(continueShoppingButton));
        return new ProductsPage(driver);
    }

    public String getActualButtonText() {
        return driver.findElement(addToCartButton).getText();
    }

    public String getExpectedButtonText() {
        return expectedButtonText;
    }
}