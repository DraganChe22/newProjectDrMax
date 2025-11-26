package appTests;

import org.junit.Assert;
import org.junit.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LogInPage;
import pages.SearchPage;

import java.time.Duration;

public class BuyFlowTest extends BaseTest{


//    objekat

    LogInPage loginObject = new LogInPage(driver, Duration.ofSeconds(10));
    SearchPage searchObject = new SearchPage(driver, Duration.ofSeconds(10));
    CartPage cartObject = new CartPage(driver, Duration.ofSeconds(10));
    CheckoutPage checkoutObject = new CheckoutPage(driver, Duration.ofSeconds(10));

//    test buyFlow

    @Test
    public void buyflowTest() throws InterruptedException {
        loginObject.validLogIn();

        searchObject.searchBook();

        cartObject.addToCartAction();

        checkoutObject.cartMethod();

        checkoutObject.selectZipCode("16240 Medveđa");

        checkoutObject.continueCartMethod();

        Assert.assertTrue(checkoutObject.isDisplayed(checkoutObject.kupovinaButton));

    }
}
