package flows;

import com.kabeel.framework.config.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import com.kabeel.framework.utils.TestDataReader;

/**
 * Reusable business flows used by many test classes (precondition steps).
 * Put a flow here when more than one test class needs it, instead of calling another test class.
 */
public final class LoginFlow {

    private static final String ACCOUNT_URL = "index.php?route=account/account";

    private LoginFlow() {
    }

    @Step("Login with the data set '{dataKey}'")
    public static LoginPage login(WebDriver driver, String dataKey) {
        TestDataReader data = new TestDataReader("login");
        return new LoginPage(driver)
                .clickMyAccountBtnBase()
                .clickLoginBtn()
                .enterEmail(data.get(dataKey + ".email"))
                .enterPassword(data.get(dataKey + ".password"))
                .clickLoginBtn();
    }

    @Step("Login with the valid user")
    public static void loginWithValidUser(WebDriver driver) {
        login(driver, "validLogin").waitForNextPage();
        Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.url(ACCOUNT_URL), "Valid login failed: URL mismatch.");
    }
}
