package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LogInPage extends BasePage{


//    lokatori

    public By logInButton = By.xpath("(//*[text()=\"Prijava\"]) [1]");
    public By emailField = By.id("broj-f");
    public By passwordField = By.id("lozinka-f");
    public By ulogujSeButton = By.id("form-prijava-s");

//    asertacija lokatori

    public By asertacijaValidLogIn = By.xpath("//*[text()=\"Dragan Đoric\"]");
    public By asertacijaEmptyFields = By.xpath("(//*[text()=\"Polje je obavezno\"]) [1]");

//    konstruktor

    public LogInPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

//    metoda validanLogIn

    public void validLogIn(){
        click(logInButton);
        type(emailField, "djoricidragan@gmail.com");
        type(passwordField, "Password1234");
        click(ulogujSeButton);
    }

//    asertacija za validanLogin

    public String getValidLoginText() {
        return driver.findElement(asertacijaValidLogIn).getText();
    }

//    metoda nevalidanLogIn

    public void invalidBothLogIn() {
        click(logInButton);
        type(emailField, "asdfghjkl@gmail.com");
        type(passwordField, "123456789");
        click(ulogujSeButton);
    }

//    asertacija za nevalidanLogin

    public String getInvalidLogin() {
        return driver.findElement(logInButton).getText();
        }

//     metoda nevalidanEmail

    public void invalidEmailLogIn(){
        click(logInButton);
        type(emailField, "ffffffff@gmail.com");
        type(passwordField, "Password1234");
        click(ulogujSeButton);
    }

//      metoda nevalidanPassword

    public void invalidPasswordLogIn(){
        click(logInButton);
        type(emailField, "djoricidragan@gmail.com");
        type(passwordField, "1234");
        click(ulogujSeButton);
    }

//    metoda prazanEmail

    public void invalidEmptyEmailLogIn() {
        click(logInButton);
        type(emailField, "");
        type(passwordField, "Password1234");
        click(ulogujSeButton);
    }

//     metoda prazanPassword

        public void invalidEmptyPasswordLogIn() {
            click(logInButton);
            type(emailField, "djoricidragan@gmail.com");
            type(passwordField, "");
            click(ulogujSeButton);
        }

//    metoda praznaPolja
    public void invalidEmptyLogIn(){
        click(logInButton);
        type(emailField, "");
        type(passwordField, "");
        click(ulogujSeButton);
    }

//    asertacija praznaPolja
    public String emptyFields(){
        return driver.findElement(asertacijaEmptyFields).getText();
    }



}
