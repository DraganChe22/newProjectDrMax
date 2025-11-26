package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends BasePage {


    public By cartIcon = By.id("korpa_broj");
    public By nextButtonOne = By.id("korpa-dalje");
    public By nextButtonTwo = By.id("nastaviDalje");
    public By nacinPlacanja = By.xpath("//*[text()=\"Pouzećem - kurir\"]");
    public By nextButtonThree = By.xpath("//*[text()=\"Dalje\"]");
    public By slazemSeCheckBox = By.cssSelector("label[for=\"potvrda\"]");
    public By saglasanSamCheckBox = By.cssSelector("label[for=\"potvrda2\"]");
    public By kupovinaButton = By.xpath("//*[text()=\"Kupovina\"]");
    public By zipCode = By.id("mesto-k-select-selectized");
    public By asertacijaPosleDalje = By.xpath("//*[text()=\"2. Lični podaci\"]");


    public CheckoutPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void cartIconClick(){
        click(cartIcon);
    }

    public void cartMethod(){
        click(cartIcon);
        click(nextButtonOne);
    }


//    public void zipcodeinput (){
//        click(zipCode);
//        driver.findElement(zipCode).sendKeys("16240");
//        driver.findElement(zipCode).sendKeys(Keys.ENTER);

//    }

    public void selectZipCode(String zip) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

    // čekanje i klik na polje
        WebElement zipInput = wait.until(ExpectedConditions.elementToBeClickable(zipCode));
        zipInput.click();

    // upis broja i Enter
        zipInput.sendKeys(zip);
        zipInput.sendKeys(Keys.ENTER);
    }

    public void continueCartMethod (){
        click(nextButtonTwo);
        click(nacinPlacanja);
        click(nextButtonThree);
        click(slazemSeCheckBox);
        click(saglasanSamCheckBox);
    }

    public String getValidAssert() {
        return driver.findElement(asertacijaPosleDalje).getText();
    }

}

