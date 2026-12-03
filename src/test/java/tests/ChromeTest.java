package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

public class ChromeTest {

    @BeforeTest
    public void setUp() {
        // WebDriver initialization (Selenium 4 manages drivers automatically)
      //  WebDriver driver = new ChromeDriver();
        WebDriver driver = new SafariDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com");
    }

    public static void main() throws InterruptedException {



        System.out.println("Hello everyone");
        WebDriver driver = new SafariDriver();
        driver.get("https://www.saucedemo.com");
        Thread.sleep(3000);
        System.out.println("In the website");
        driver.manage().window().maximize();
        driver.quit();

    }
}
