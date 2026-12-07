package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.DataFactory;

public class ProductsTests extends BaseTest {

    private ProductsPage openProducts() {
        return new HomePage(driver()).nav().goToProducts();
    }

    @Test(description = "All Products page lists products")
    public void allProductsPageListsProducts() {
        ProductsPage products = openProducts();
        Assert.assertEquals(products.title(), "ALL PRODUCTS");
        Assert.assertTrue(products.productCount() > 0, "At least one product expected");
    }

    @Test(description = "Search returns only matching products")
    public void searchReturnsMatchingProducts() {
        ProductsPage products = openProducts().search("Jeans");
        Assert.assertEquals(products.title(), "SEARCHED PRODUCTS");

        var names = products.productNames();
        Assert.assertFalse(names.isEmpty(), "Search results should not be empty");

        SoftAssert soft = new SoftAssert();
        names.forEach(n -> soft.assertTrue(n.toLowerCase().contains("jeans"), "Unexpected result: " + n));
        soft.assertAll();
    }

    @Test(description = "Product details page shows name, category, brand, availability, condition")
    public void productDetailsShowsInformation() {
        ProductDetailsPage details = openProducts().openDetails(1);

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(details.name(), "Blue Top");
        soft.assertTrue(details.category().contains("Women > Tops"), "Category: " + details.category());
        soft.assertTrue(details.brand().contains("Polo"), "Brand: " + details.brand());
        soft.assertTrue(details.availability().contains("In Stock"), "Availability: " + details.availability());
        soft.assertTrue(details.condition().contains("New"), "Condition: " + details.condition());
        soft.assertFalse(details.price().isBlank(), "Price should be displayed");
        soft.assertAll();
    }

    @Test(description = "Filter by category: Women > Dress")
    public void filterByWomenDressCategory() {
        ProductsPage products = openProducts().openCategory("Women", "Dress");
        Assert.assertEquals(products.title(), "WOMEN - DRESS PRODUCTS");
        Assert.assertTrue(products.productCount() > 0);
    }

    @Test(description = "Filter by brand: Polo")
    public void filterByPoloBrand() {
        ProductsPage products = openProducts().openBrand("Polo");
        Assert.assertEquals(products.title(), "BRAND - POLO PRODUCTS");
        Assert.assertTrue(products.productCount() > 0);
    }

    @Test(description = "A visitor can write a review on a product")
    public void writeReviewOnProduct() {
        ProductDetailsPage details = openProducts().openDetails(1);
        details.writeReview("QA Reviewer", DataFactory.randomEmail(), "Great quality, fits well.");
        Assert.assertEquals(details.reviewSuccessMessage(), "Thank you for your review.");
    }
}
