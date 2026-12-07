package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends BasePage {

    private static final By TITLE = By.cssSelector(".features_items h2.title");
    private static final By PRODUCT_CARDS = By.cssSelector(".features_items .product-image-wrapper");
    private static final By PRODUCT_NAMES = By.cssSelector(".features_items .productinfo p");
    private static final By SEARCH_INPUT = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return textOf(TITLE);
    }

    public int productCount() {
        wait.until(d -> !d.findElements(PRODUCT_CARDS).isEmpty());
        return findAll(PRODUCT_CARDS).size();
    }

    public List<String> productNames() {
        wait.until(d -> !d.findElements(PRODUCT_NAMES).isEmpty());
        return findAll(PRODUCT_NAMES).stream()
                .map(e -> e.getAttribute("textContent").trim())
                .toList();
    }

    public ProductsPage search(String term) {
        type(SEARCH_INPUT, term);
        click(SEARCH_BUTTON);
        return this;
    }

    public ProductsPage openCategory(String parent, String subCategory) {
        click(By.cssSelector(".left-sidebar a[href='#" + parent + "']"));
        click(By.xpath("//div[@id='" + parent + "']//a[normalize-space()='" + subCategory + "']"));
        return this;
    }

    public ProductsPage openBrand(String brand) {
        click(By.xpath("//div[contains(@class,'brands-name')]//a[contains(@href,'/brand_products/" + brand + "')]"));
        return this;
    }

    /** Adds product by its site id (1 = Blue Top, 2 = Men Tshirt ...) and returns the popup. */
    public CartModal addToCartById(int productId) {
        jsClick(By.cssSelector(".productinfo a.add-to-cart[data-product-id='" + productId + "']"));
        CartModal modal = new CartModal(driver);
        modal.isVisible();
        return modal;
    }

    public ProductDetailsPage openDetails(int productId) {
        click(By.cssSelector("a[href='/product_details/" + productId + "']"));
        return new ProductDetailsPage(driver);
    }

    public List<WebElement> cards() {
        return findAll(PRODUCT_CARDS);
    }
}
