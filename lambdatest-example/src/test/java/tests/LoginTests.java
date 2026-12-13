package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.config.ConfigReader;
import flows.LoginFlow;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import com.kabeel.framework.utils.TestDataReader;

@Epic("Authentication")
@Feature("Login Feature")
public class LoginTests extends BaseTest {

    private final TestDataReader data = testData("login");
    LoginPage login;

    @BeforeClass
    public void initPages() {
        login = new LoginPage(driver);
    }

    @Test(priority = 1)
    @Story("Valid Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test login with valid email and password")
    public void testValidLogin() {

        fillData("validLogin");
        login.waitForNextPage();
        Assert.assertEquals(
                driver.getCurrentUrl(),
                ConfigReader.url("index.php?route=account/account"),
                "Valid login failed: URL mismatch."
        );

    }

    @Test(priority = 2)
    @Story("Invalid Login - Email")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test login with invalid email and valid password")
    public void invalidLoginEmail() throws InterruptedException {
        fillData("invalidEmail");
        login.verifyLoginError();
    }
    @Test(priority = 3)
    @Story("Invalid Login - Password")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test login with valid email and invalid password")
    public void invalidLoginPassword() throws InterruptedException {
        fillData("invalidPassword");
        login.verifyLoginError();
    }
    @Test(priority = 4)
    @Story("test logout")
    @Severity(SeverityLevel.NORMAL)
    @Description("test logout after login")
    public void testLogout(){
        LoginFlow.loginWithValidUser(driver);
        login.hoverMyAcount()
                .clickSpecificBtn("My account","Logout");
        Assert.assertEquals(
                driver.getCurrentUrl(),
                ConfigReader.url("index.php?route=account/logout"),
                "logoutFailed"
        );

    }

    @Step("Fill login form with data key: {dataKey}")
    public void fillData(String dataKey) {
        login.clickMyAccountBtnBase()
                .clickLoginBtn()
                .enterEmail(data.get(dataKey + ".email"))
                .enterPassword(data.get(dataKey + ".password"))
                .clickLoginBtn();
    }
    @AfterMethod(alwaysRun = true)
    public void logout() {
        clearCookies();
    }
}

