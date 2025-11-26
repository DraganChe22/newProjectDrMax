package appTests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.LogInPage;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class LogInTests extends BaseTest{

    //    objekat

    LogInPage loginObject = new LogInPage(driver, Duration.ofSeconds(10));


//test validanLogIn

    @Test
    public void validTest() {
        loginObject.validLogIn();
        Assert.assertTrue(loginObject.getValidLoginText().contains("Dragan Đoric"));

//        Assert.assertTrue(driver.findElement(loginObject.asertacijaValidLogIn).getText().contains("Dragan"));

//        WebElement confirmation = driver.findElement(By.xpath("//*[text()=\"Dragan Đoric\"]"));
//        assertTrue(confirmation.isDisplayed());
    }

    //test nevalidanLogIn

    @Test
    public void invalidEmilPasswordTest() {
        loginObject.invalidBothLogIn();
        Assert.assertTrue(loginObject.getInvalidLogin().contains("Prijava"));
    }

    //test nevalidanEmail

    @Test
    public void invalidEmailTest() {
        loginObject.invalidEmailLogIn();
        Assert.assertTrue(loginObject.getInvalidLogin().contains("Prijava"));
    }

    //test nevalidanPassword

    @Test
    public void invalidPasswordTest() {
        loginObject.invalidPasswordLogIn();
        Assert.assertTrue(loginObject.getInvalidLogin().contains("Prijava"));
    }

    //test prazanMail

    @Test
    public void emptyEmailTest() {
        loginObject.invalidEmptyEmailLogIn();
        Assert.assertTrue(loginObject.emptyFields().contains("Polje je obavezno"));
    }

    //test prazanPassword

    @Test
    public void emptyPasswordTest() {
        loginObject.invalidEmptyPasswordLogIn();
        Assert.assertTrue(loginObject.emptyFields().contains("Polje je obavezno"));
    }

    //test praznaPolja

    @Test
    public void emptyFieldsTest() {
        loginObject.invalidEmptyLogIn();
        Assert.assertTrue(loginObject.emptyFields().contains("Polje je obavezno"));
    }







}
