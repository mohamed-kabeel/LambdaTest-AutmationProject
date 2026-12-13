package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.kabeel.framework.utils.Log;

import static com.kabeel.framework.utils.ElementActions.clickButton;
import static com.kabeel.framework.utils.ElementActions.enterText;
import static com.kabeel.framework.utils.ElementUtils.checkElementVisibility;

public class SignUpPage extends AccountBase<SignUpPage> {
    private By firtName = By.id("input-firstname");
    private By lastName = By.id("input-lastname");
    private By email = By.id("input-email");
    private By telphone = By.id("input-telephone");
    private By password = By.id("input-password");
    private By confirmPassword = By.id("input-confirm");
    private By subscribeYes = By.id("input-newsletter-yes");
    private By subscribeNo = By.id("input-newsletter-no");
    private By inputAgree = By.xpath("//*[@id =\"input-agree\"]/..");
    private By continueBtn = By.cssSelector("[class=\"btn btn-primary\"]");

    private By firstNameError = By.xpath("//input[@id=\"input-firstname\"]/..//div");
    private By lastNameError = By.xpath("//input[@id=\"input-lastname\"]/..//div");
    private By emailError = By.xpath("//input[@id=\"input-email\"]/..//div");
    private By telphoneError = By.xpath("//input[@id=\"input-telephone\"]/..//div");
    private By passwordError = By.xpath("//input[@id=\"input-password\"]/..//div");
    private By confirmPasswordError = By.xpath("//input[@id=\"input-confirm\"]/..//div");
    private By agreeError = By.xpath("//input[@id=\"input-agree\"]/..//div");



    public SignUpPage(WebDriver driver) {
        super(driver);
    }


        @Step("Enter First Name: {0}")
        public SignUpPage enterFirstName(String s){
            enterText(driver,firtName,s);
            return this;
        }

        @Step("Enter Last Name: {0}")
        public SignUpPage enterLastName(String s){
            enterText(driver,lastName,s);
            return this;
        }

        @Step("Enter Email: {0}")
        public SignUpPage enterEmail(String s){
            enterText(driver,email,s);
            return this;
        }

        @Step("Enter Telephone: {0}")
        public SignUpPage enterTelphone(String s){
            enterText(driver,telphone,s);
            return this;
        }

        @Step("Enter Password: {0}")
        public SignUpPage enterPassword(String s){
            enterText(driver,password,s);
            return this;
        }

        @Step("Enter Confirm Password: {0}")
        public SignUpPage enterConfirmPassword(String s){
            enterText(driver,confirmPassword,s);
            return this;
        }

        @Step("Click Subscribe Yes")
        public SignUpPage clickSubscribeYes(){
            clickButton(driver,subscribeYes);
            return this;
        }

        @Step("Click Subscribe No")
        public SignUpPage clickSubscribeNo(){
            clickButton(driver,subscribeNo);
            return this;
        }

        @Step("Click Input Agree")
        public SignUpPage clickInputAgree(){
            clickButton(driver,inputAgree);
            return this;
        }

        @Step("Click Continue Button")
        public SignUpPage clickContinueBtn(){
            clickButton(driver,continueBtn);
            return this;
        }

        //@Step("Verify First Name Error")
        /*public SignUpPage verifyFirstNameError(){
            softAssert.assertTrue(checkElementVisibility(driver,firstNameError));
            return this;
        }

        //@Step("Verify Last Name Error")
        public SignUpPage verifyLastNameError(){
            Log.info("ver"+checkElementVisibility(driver,lastNameError));
            softAssert.assertTrue(checkElementVisibility(driver,lastNameError));
            return this;
        }

        //@Step("Verify Email Error")
        public SignUpPage verifyEmailError(){
            softAssert.assertTrue(checkElementVisibility(driver,emailError));
            return this;
        }

        //@Step("Verify Telephone Error")
        public SignUpPage verifyTelphoneError(){
            softAssert.assertTrue(checkElementVisibility(driver,telphoneError));
            return this;
        }

        //@Step("Verify Password Error")
        public SignUpPage verifyPasswordError(){
            softAssert.assertTrue(checkElementVisibility(driver,passwordError));
            return this;
        }

        //@Step("Verify Confirm Password Error")
        public SignUpPage verifyConfirmPasswordError(){
            softAssert.assertTrue(checkElementVisibility(driver,confirmPasswordError));
            return this;
        }

        //@Step("Verify Agree Error")
        public SignUpPage verifyAgreeError(){
            softAssert.assertTrue(checkElementVisibility(driver,agreeError));
            return this;
        }*/

    public SignUpPage verifyFirstNameError() {
        boolean visible = checkElementVisibility(driver, firstNameError);
        Log.info("Verifying First Name error visibility: " + visible);
        softAssert.assertTrue(visible, "First Name error message should be visible.");
        return this;
    }

    public SignUpPage verifyLastNameError() {
        boolean visible = checkElementVisibility(driver, lastNameError);
        Log.info("Verifying Last Name error visibility: " + visible);
        softAssert.assertTrue(visible, "Last Name error message should be visible.");
        return this;
    }

    public SignUpPage verifyEmailError() {
        boolean visible = checkElementVisibility(driver, emailError);
        Log.info("Verifying Email error visibility: " + visible);
        softAssert.assertTrue(visible, "Email error message should be visible.");
        return this;
    }

    public SignUpPage verifyTelphoneError() {
        boolean visible = checkElementVisibility(driver, telphoneError);
        Log.info("Verifying Telephone error visibility: " + visible);
        softAssert.assertTrue(visible, "Telephone error message should be visible.");
        return this;
    }

    public SignUpPage verifyPasswordError() {
        boolean visible = checkElementVisibility(driver, passwordError);
        Log.info("Verifying Password error visibility: " + visible);
        softAssert.assertTrue(visible, "Password error message should be visible.");
        return this;
    }

    public SignUpPage verifyConfirmPasswordError() {
        boolean visible = checkElementVisibility(driver, confirmPasswordError);
        Log.info("Verifying Confirm Password error visibility: " + visible);
        softAssert.assertTrue(visible, "Confirm Password error message should be visible.");
        return this;
    }

    public SignUpPage verifyAgreeError() {
        boolean visible = checkElementVisibility(driver, agreeError);
        Log.info("Verifying Agree checkbox error visibility: " + visible);
        softAssert.assertTrue(visible, "Agree checkbox error message should be visible.");
        return this;
    }
}



