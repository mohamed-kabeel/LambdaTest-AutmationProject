package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** SauceDemo login page (https://www.saucedemo.com/). */
public class LoginPage extends SiteBasePage<LoginPage> {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginBtn      = By.id("login-button");
    private final By errorMessage  = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Enter username '{username}' and password")
    public LoginPage enterCredentials(String username, String password) {
        if (!username.isEmpty()) type(usernameInput, username);
        if (!password.isEmpty()) type(passwordInput, password);
        return this;
    }

    @Step("Click Login")
    public LoginPage clickLogin() {
        click(loginBtn);
        return this;
    }

    /** Fills the form and clicks Login; on success the browser lands on the Products page. */
    public ProductsPage loginAs(String username, String password) {
        enterCredentials(username, password).clickLogin();
        return new ProductsPage(driver);
    }

    public boolean isErrorShown() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginButtonShown() {
        return isDisplayed(loginBtn);
    }
}
