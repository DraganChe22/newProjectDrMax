package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class SearchPage extends BasePage{

//  lokatori

    public By searchField = By.id("pretraga_rec");
    public By searchButton = By.id("pretraga_submit");
    public By product2Pac = By.xpath("//*[text()=\"Tupak Šakur: Autorizovana biografija\"]");
    public By thereIsNoProduct = By.xpath("//*[text()=\"Žao nam je, nemamo ovaj naslov u ponudi.\"]");
    public By pageDoesNotExist = By.xpath("//*[text()=\"Tražena stranica ne postoji\"]");
    public By emptySearchErrorMessage = By.xpath("//*[text()=\"Minimalan broj slova za pretragu je 2\"]");

//  konstruktor

    public SearchPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    
//    public void searchAndClickOnProduct (){
//        driver.findElement(searchField).sendKeys("Tupak");
//        click(searchButton);
//        click(product2Pac);
//    }

//    metoda searchKnjiga

    public void searchBook (){
        type(searchField, "Tupak");
        click(searchButton);
    }

    //  metoda searchSlova

    public void abcdSearch (){
        type(searchField, "abcdefghjkl");
        click(searchButton);
    }

//    metoda searchSpecijalniKarakteri

    public void specialCharactersSearch() {
        type(searchField, "][\\'/*-+");
        click(searchButton);
    }

    public void emptySearch() {
        type(searchField, "");
        click(searchButton);
    }









}
