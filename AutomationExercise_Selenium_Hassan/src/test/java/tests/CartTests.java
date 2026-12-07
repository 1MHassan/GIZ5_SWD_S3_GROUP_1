package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class CartTests extends BaseTest {

    @Test(description = "Two products added to the cart appear with correct price, quantity and total")
    public void addTwoProductsToCart() {
        ProductsPage products = new HomePage(driver()).nav().goToProducts();

        products.addToCartById(1).continueShopping();
        CartPage cart = products.addToCartById(2).viewCart();

        Assert.assertTrue(cart.isLoaded());
        Assert.assertEquals(cart.rowCount(), 2, "Cart should contain 2 products");

        SoftAssert soft = new SoftAssert();
        for (int id : new int[]{1, 2}) {
            soft.assertEquals(cart.quantityOf(id), 1, "Quantity of product " + id);
            soft.assertEquals(cart.totalOf(id), cart.priceOf(id) * cart.quantityOf(id), "Total of product " + id);
        }
        soft.assertAll();
    }

    @Test(description = "Quantity chosen on the details page is carried to the cart")
    public void quantityFromDetailsPageIsInCart() {
        ProductDetailsPage details = new HomePage(driver()).nav().goToProducts().openDetails(1);
        CartPage cart = details.setQuantity(4).addToCart().viewCart();

        Assert.assertEquals(cart.quantityOf(1), 4);
        Assert.assertEquals(cart.totalOf(1), cart.priceOf(1) * 4);
    }

    @Test(description = "Removing the only product empties the cart")
    public void removeProductEmptiesCart() {
        ProductsPage products = new HomePage(driver()).nav().goToProducts();
        CartPage cart = products.addToCartById(1).viewCart();
        Assert.assertEquals(cart.rowCount(), 1);

        cart.remove(1);
        Assert.assertTrue(cart.isEmpty(), "'Cart is empty!' should be displayed");
    }
}
