package appTests;

import org.junit.Assert;
import org.junit.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.SearchPage;

import java.time.Duration;

public class CartTests extends BaseTest{

//    objekat

    CartPage cartObject = new CartPage(driver, Duration.ofSeconds(10));
    SearchPage searchObject = new SearchPage(driver, Duration.ofSeconds(10));
    CheckoutPage checkoutObject = new CheckoutPage(driver, Duration.ofSeconds(10));


//test za dodavanjeUkorpu

    @Test
    public void addToCartTest() {
        searchObject.searchBook();
        cartObject.addToCartAction();
        Assert.assertTrue(driver.findElement(cartObject.cartIcon).getText().contains("1"));
    }

//test za dodavanje u WishList

    @Test
    public void addToWishlistTest() {
        searchObject.searchBook();
        cartObject.addToWishlistAction();
//        Assert.assertTrue(driver.findElement(cartObject.wishlistIcon).getText().contains("1"));
        Assert.assertTrue(cartObject.assertWishlist().contains("1"));

    }

//    test za brizanjeIzKorpe

    @Test
    public void eraseFromCart() {
        searchObject.searchBook();
        cartObject.addToCartAction();
        checkoutObject.cartIconClick();
        cartObject.eraseProduct();
        Assert.assertTrue(driver.findElement(cartObject.cartIcon).getText().contains("0"));

    }
}
