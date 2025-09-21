package actions.PageObjects;

import actions.Commons.BasePage;
import interfaces.PageUIs.HomePageUI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageObject extends BasePage {
   // protected WebDriver driver;
    public HomePageObject( WebDriver driver) {
        super(driver);

    }

    public void clickRegisterLink() {
        // Implement the method to click on the register link
        click(driver, HomePageUI.REGISTER_LINK);

    }

}
