package appTests;

import org.junit.Assert;
import org.junit.Test;
import pages.HomePage;

import java.time.Duration;

public class HomePageTests extends BaseTest{

    HomePage homePageObject = new HomePage(driver, Duration.ofSeconds(10));


    @Test
    public void logoIsOnTheSpot() {
        homePageObject.isLogoIsVisible();
        Assert.assertTrue(driver.findElement(homePageObject.logoLaguna).isDisplayed());
    }

    @Test
    public void homePageMenuIsOnTheSpot() {
        homePageObject.isHomePageMenuIsVisible();
        Assert.assertTrue(driver.findElement(homePageObject.homePageMenu).isDisplayed());
    }

    @Test
    public void homePageIsOnTheSpot() {
        homePageObject.isHomePageIsVisible();
        Assert.assertTrue(driver.findElement(homePageObject.homePage).isDisplayed());
    }

    @Test
    public void searchFieldIsOnTheSpot() {
        homePageObject.isSearchFieldIsVisible();
        Assert.assertTrue(driver.findElement(homePageObject.searchField).isDisplayed());
    }

    @Test
    public void logInButtonIsOnTheSpot() {
        homePageObject.isLogInButtonIsVisible();
        Assert.assertTrue(driver.findElement(homePageObject.logInButton).isDisplayed());
    }
}
