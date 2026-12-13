package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.utils.TestDataReader;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

@Epic("SauceDemo")
@Feature("Login")
public class LoginTests extends BaseTest {

    private final TestDataReader data = testData("login");
    private LoginPage loginPage;

    @BeforeMethod                      // BaseTest has already opened baseUrl (the login page)
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)     // every test starts logged out
    public void logout() {
        clearCookies();
    }

    @Test(description = "Valid username and password log the user in")
    @Story("Valid login")
    @Severity(SeverityLevel.BLOCKER)
    public void validLoginOpensProductsPage() {
        ProductsPage products = loginPage
                .loginAs(data.get("valid.username"), data.get("valid.password"))
                .waitUntilLoaded();

        Assert.assertTrue(products.getCurrentUrl().contains("inventory.html"), "Should land on the inventory page");
        Assert.assertEquals(products.getPageTitle(), data.get("expected.productsTitle"));
    }

    @Test(description = "Wrong username and password show an error")
    @Story("Invalid login")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidLoginShowsError() {
        loginPage.enterCredentials(data.get("invalid.username"), data.get("invalid.password"))
                 .clickLogin();

        Assert.assertTrue(loginPage.isErrorShown(), "Error message should be shown");
        Assert.assertEquals(loginPage.getErrorMessage(), data.get("expected.invalidError"));
        Assert.assertTrue(loginPage.isLoginButtonShown(), "User should stay on the login page");
    }

    @Test(description = "Empty username and password show 'Username is required'")
    @Story("Empty login")
    @Severity(SeverityLevel.NORMAL)
    public void emptyLoginShowsError() {
        loginPage.enterCredentials(data.get("empty.username"), data.get("empty.password"))
                 .clickLogin();

        Assert.assertTrue(loginPage.isErrorShown(), "Error message should be shown");
        Assert.assertEquals(loginPage.getErrorMessage(), data.get("expected.emptyError"));
    }
}
