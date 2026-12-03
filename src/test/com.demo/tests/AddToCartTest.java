package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

import java.time.Duration;

public class AddToCartTest extends BaseTest{


    ProductsPage productsPage;
    LoginPage loginPage;
    String itemToBuy;

    public void loginToProductsPage() {

        loginPage = new LoginPage(driver);

        productsPage = loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login was unsuccessful"
        );
    }

    @Test(description = "Verify adding a specific item to cart updates badge count")
    public void testAddSingleProductToCart() throws InterruptedException {
        loginToProductsPage();
        Thread.sleep(8000);

       // homePage = new HomePage(driver);
        itemToBuy = "Sauce Labs Backpack";

        productsPage.addProductToCartByName(itemToBuy);
        Thread.sleep(8000);

        int cartCount = productsPage.getCartItemCount();
        Assert.assertEquals(cartCount, 1, "Cart badge count did not increment to 1.");
        productsPage.removeItemFromCart(itemToBuy);
        Thread.sleep(8000);
    }

    @Test(description = "Verify adding multiple distinct items updates the badge count")
    public void testAddMultipleProductsToCart() throws InterruptedException {
        loginToProductsPage();
        productsPage.addProductToCartByName("Sauce Labs Backpack");
        Thread.sleep(8000);
        productsPage.addProductToCartByName("Sauce Labs Bike Light");

        int cartCount = productsPage.getCartItemCount();
        Assert.assertEquals(cartCount, 2, "Cart badge count did not increment to 2.");
        Thread.sleep(8000);
    }

    @Test()
    public void testClickOnCartBadge(){
        loginToProductsPage();
        itemToBuy = "Sauce Labs Backpack";
        productsPage.addProductToCartByName(itemToBuy);
        productsPage.openCart();

    }
    @Test()
    public void testAddItemAndCheckOut() throws InterruptedException {
        loginToProductsPage();
        itemToBuy = "Sauce Labs Backpack";

        productsPage.addProductToCartByName(itemToBuy);

        CartPage cartPage = productsPage.openCart();
       testClickOnCartBadge();
       Thread.sleep(8000);
    }
}