package appTests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import pages.HomePage;
import pages.SearchPage;

import java.time.Duration;

public class SearchTests extends BaseTest{

//    objekat

    SearchPage searchObject = new SearchPage(driver, Duration.ofSeconds(10));
    HomePage homePageObject = new HomePage(driver, Duration.ofSeconds(10));


//    test Knjiga

    @Test
    public void searchTwoPackTest() {
        searchObject.searchBook();
        Assert.assertTrue(driver.findElement(searchObject.product2Pac).isDisplayed());
    }

//    test bezvezeSlova

    @Test
    public void goofyLettersSearchTest() {
        searchObject.abcdSearch();
        Assert.assertTrue(driver.findElement(searchObject.thereIsNoProduct).isDisplayed());
    }

//    test specijalniKarakteri

    @Test
    public void goofySpecialCharacterSearchTest() {
        searchObject.specialCharactersSearch();
        Assert.assertTrue(driver.findElement(searchObject.pageDoesNotExist).isDisplayed());
    }

    //    test prazanSearch

//    @Test
//    public void emptySearchTest() {
//        searchObject.emptySearch();
//        Assert.assertTrue(driver.findElement(searchObject.emptySearchErrorMessage).getText().contains("\"Minimalan broj slova za pretragu je 2\""));
//    }

//    test prazanSearch

    @Test
    public void emptySearchFieldTest() {
        searchObject.emptySearch();
        Assert.assertTrue(driver.findElement(homePageObject.homePage).isDisplayed());    }
}
