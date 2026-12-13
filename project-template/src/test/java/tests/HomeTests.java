package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.utils.TestDataReader;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

/** Example test class. BaseTest opens the browser on baseUrl before each test and closes it after the class. */
@Epic("My Project")
@Feature("Home page")
public class HomeTests extends BaseTest {

    private final TestDataReader data = testData("home");

    @Test(description = "Home page shows the expected title and heading")
    @Severity(SeverityLevel.CRITICAL)
    public void homePageShowsHeading() {
        HomePage home = new HomePage(driver);
        Assert.assertEquals(home.getTitle(), data.get("expected.title"));
        Assert.assertEquals(home.getHeading(), data.get("expected.heading"));
    }
}
