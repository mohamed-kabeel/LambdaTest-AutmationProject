package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import static com.kabeel.framework.utils.ElementActions.*;
import static com.kabeel.framework.utils.ElementUtils.checkElementVisibility;
import static com.kabeel.framework.utils.WaitUtils.fluentWait;

public class PasswordPage extends AccountBase<PasswordPage> {
    private By password = By.id("input-password");
    private By confirmPassword = By.id("input-confirm");
    private By continueBtn = By.cssSelector("[class=\"btn btn-primary\"]");
    private By passwordError = By.xpath("//input[@id=\"input-password\"]/..//div");
    private By confirmPasswordError = By.xpath("//input[@id=\"input-confirm\"]/..//div");
    private By successafulAlert = By.cssSelector("[class = \"alert alert-success alert-dismissible\"]");
    public PasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Enter password: {0}")
    public PasswordPage enterPassword(String s){
        enterText(driver,password,s);
        return this;
    }
    
    @Step("Enter confirm password: {0}")
    public PasswordPage enterConfirmPassword(String s){
        enterText(driver,confirmPassword,s);
        return this;
    }
    
    @Step("Click continue button")
    public PasswordPage clickContinueBtn(){
        clickButton(driver,continueBtn);
        return this;
    }
    public String getAlertText(){
        return getDataFromElement(driver,successafulAlert);
    }
    
    @Step("Verify password error message is displayed")
    public void verifyPasswordError(){
        fluentWait(driver,passwordError,5000).until(ExpectedConditions.elementToBeClickable(passwordError));
        Assert.assertTrue(checkElementVisibility(driver,passwordError));
    }
    
    @Step("Verify confirm password error message is displayed")
    public void verifyConfirmPasswordError(){
        Assert.assertTrue(checkElementVisibility(driver,confirmPasswordError));
    }
    public void  verifysuccessifulAlert(){
        Assert.assertTrue(getAlertText().contains("Success: Your password has been successfully updated."));
    }


}
