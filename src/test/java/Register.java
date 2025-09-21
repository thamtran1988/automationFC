import actions.PageObjects.HomePageObject;
import actions.PageObjects.RegisterPageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Register {
    // declare variables
   public  WebDriver driver;
   //private HomePageObject homePage;
    //preconditions
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // initialize WebDriver
        // navigate to the registration page
    }
    //steps
    @Test
    public void registerTest() {
        HomePageObject homePage = new HomePageObject(driver);
        homePage.clickRegisterLink();

        RegisterPageObject registerPage = new RegisterPageObject(driver);
        registerPage.registerInfor("M","jonh","Obara","john@yomail.com","123456","123456");
        registerPage.clickRegisterButton();

        // verify successful registration
        Assert.assertEquals(registerPage.getRegisterSuccessMessage(), "Your registration completed");
    }

    //postconditions
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
