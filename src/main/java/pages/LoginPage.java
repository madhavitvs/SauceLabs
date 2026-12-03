package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {
    WebDriver driver;


    private final By emailField = By.id("user-name");
    //private By EmailFieldDataTest = By.cssSelector("[data-testid='submit-button']");
    private final By passwordField= By.id ("password");
    private final By Login= By.id("login-button");
    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    public ProductsPage login(String emailId,String password){
        driver.findElement(emailField).sendKeys(emailId);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(Login).click();
        return new ProductsPage(driver);
    }
    public boolean isErrorMessageDisplayed() {

        return driver.findElement(errorMessage).isDisplayed();
    }

}
