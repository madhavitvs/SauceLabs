package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import java.time.Duration;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {

                {"standard_user", "secret_sauce",true},
                {"wrong_user", "secret_sauce",false},
                {"standard_user", "wrong123",false},
                {"", "secret_sauce",false}

        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password,boolean expectedResult) {

        loginPage = new LoginPage(driver);
        loginPage.login(username,password);

        if (expectedResult) {

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"), "Login should be successful");


        } else {

            Assert.assertTrue(
                    loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed"
            );

        }
    }
    }




