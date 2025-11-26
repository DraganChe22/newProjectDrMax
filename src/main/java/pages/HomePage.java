package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class HomePage extends BasePage{

//    lokatori

    public By homePage = By.id("index_page");
    public By homePageMenu = By.id("glavni-meni-wrapper");
    public By logoLaguna = By.xpath("//img[@src=\"https://laguna.rs/__public/img/template/logo-laguna-2019.png\"]");
    public By searchField = By.id("pretraga_rec");
    public By logInButton = By.xpath("(//*[text()=\"Prijava\"]) [1]");

//    komstruktor

    public HomePage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

//    metoda homePage

    public void isHomePageIsVisible (){
        driver.get("https://laguna.rs/");
        isDisplayed(homePage);
    }

    //    metoda homePageLogo

    public void isLogoIsVisible (){
        driver.get("https://laguna.rs/");
        isDisplayed(logoLaguna);
    }

    //    metoda homePageMenu

    public void isHomePageMenuIsVisible (){
        driver.get("https://laguna.rs/");
        isDisplayed(homePageMenu);
    }

    //    metoda homePageSearchField

    public void isSearchFieldIsVisible (){
        driver.get("https://laguna.rs/");
        isDisplayed(searchField);
    }

    //    metoda homePageLogInButton

    public void isLogInButtonIsVisible (){
        driver.get("https://laguna.rs/");
        isDisplayed(logInButton);
    }







}
