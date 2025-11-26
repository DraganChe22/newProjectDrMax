package appTests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import pages.CartPage;
import pages.CheckoutPage;
import pages.SearchPage;

import java.time.Duration;

public class CheckoutTest extends BaseTest{

//    objekat

    CheckoutPage checkoutObject = new CheckoutPage(driver, Duration.ofSeconds(10));
    CartPage cartObject = new CartPage(driver, Duration.ofSeconds(10));
    SearchPage searchObject = new SearchPage(driver, Duration.ofSeconds(10));

    @Test
    public void provera() throws InterruptedException {
        searchObject.searchBook();
        cartObject.addToCartAction();
        checkoutObject.cartIconClick();
        Assert.assertTrue(driver.findElement(By.xpath("//*[text()=\"2. Lični podaci\"]")).isDisplayed());
    }
}
