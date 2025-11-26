package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class CartPage extends BasePage {

//    lokatori

    public By addToCartButton = By.id("dugme-korpa");
    public By wishlistButton = By.id("dugme-zelje");
    public By cartIcon = By.id("korpa_broj");
    public By wishlistIcon = By.id("zelje_broj");
    public By product2Pac = By.xpath("//*[text()=\"Tupak Šakur: Autorizovana biografija\"]");
    public By brisanjeProizvoda = By.xpath("//*[text()=\"Brisanje\"]");
    public By okButton = By.cssSelector("button[data-bb-handler=\"confirm\"]");
    public By asertacijaKorpaJePrazna = By.xpath("//*[text()=\"Korpa je prazna\"]");


//    konstruktor

    public CartPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

//    metoda dodaj u Korpu

    public void addToCartAction() {
        click(product2Pac);
        click(addToCartButton);
    }

    //    metoda dodaj u WishList

    public void addToWishlistAction() {
        click(product2Pac);
        click(wishlistButton);
    }

//    metoda za asertaciju za WishList

    public String assertWishlist(){
        return driver.findElement(wishlistIcon).getText();
    }

//    metoda za brisanje iz korpe

    public void eraseProduct (){
        click(brisanjeProizvoda);
        click(okButton);
        isDisplayed(asertacijaKorpaJePrazna);
    }

    //    metoda za asertaciju za BrisanjeIzKorpe

    public String assertEraseFromCart(){
        return driver.findElement(cartIcon).getText();
    }
}