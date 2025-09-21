package actions.PageObjects;

import actions.Commons.BasePage;
import interfaces.PageUIs.HomePageUI;
import interfaces.PageUIs.RegisterPageUI;
import org.openqa.selenium.WebDriver;

public class RegisterPageObject extends BasePage {
   //protected WebDriver driver;


    //contructor
    public   RegisterPageObject(WebDriver driver) {
        super(driver);
    }


    public void selectedGender(String gender) {
        selectRadioButton(RegisterPageUI.GENDER_RADIO,gender);
    }

    public void enterFirstName(String fristname) {
        sendKeys(RegisterPageUI.FRIST_NAME_TEXTBOX,fristname);
    }

    public void enterLastName(String lastname) {
        sendKeys(RegisterPageUI.LAST_NAME_TESTBOX,lastname);
    }

    public void enterEmail(String email) {
        sendKeys(RegisterPageUI.EMAIL_TEXTBOX,email);
    }

    public void enterPassword(String password) {
        sendKeys(RegisterPageUI.PASS_WORD_TEXTBOX,password);
    }

    public void enterConfirmPassword(String password) {
        sendKeys(RegisterPageUI.CONFIRM_PASSWORD_TEXTBOX,password);
    }

    public void clickRegisterButton() {
        click(driver,RegisterPageUI.REGISTER_BUTTON);
    }

    public void registerInfor(String gender, String fristname, String lastname, String email, String password, String confirmpassword)
    {
        selectedGender(gender);
        waitElementVisible(RegisterPageUI.FRIST_NAME_TEXTBOX);
        enterFirstName(fristname);
        waitElementVisible();
        enterLastName(lastname);
        waitElementVisible();
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmpassword);
    }
    //get text
    public String getRegisterSuccessMessage() {
        return getText(HomePageUI.SUCCESS_MESSAGE);

    }

}
