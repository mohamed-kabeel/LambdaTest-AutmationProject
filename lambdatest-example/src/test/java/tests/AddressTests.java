package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.config.ConfigReader;
import flows.LoginFlow;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.AddressPage;
import com.kabeel.framework.utils.TestDataReader;

@Epic("Address Management")
@Feature("Add New Address")
public class AddressTests extends BaseTest {

    private final TestDataReader data = testData("billingAddress");
    AddressPage addressPage;

    @BeforeClass
    public void loginAndInitPages() {
        addressPage = new AddressPage(driver);
        LoginFlow.loginWithValidUser(driver);
    }

    @BeforeMethod
    public void navigateToAddressForm() {
        addressPage
                .clickMyAccountBtnBase()
                .clickAddressBtn()
                .clickNewAddress();
    }

    @DataProvider(name = "addressData")
    public Object[][] getAddressData() {
        return new Object[][] {
                {"validData1", true},
                {"validData2", true},
                {"invalidData1", false},
                {"invalidData2", false}
        };
    }

    @Test(dataProvider = "addressData", description = "Test address form with various datasets")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Form Submission Validation")
    @Description("Submits the address form with different JSON datasets and verifies the result")
    public void testAddressForm(String objectKey, boolean shouldPass) {
        fillBillingData(objectKey);

        String expectedUrl = ConfigReader.url("index.php?route=account/address");
        if (shouldPass) {
            Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Expected valid form submission");
        } else {
            Assert.assertNotEquals(driver.getCurrentUrl(), expectedUrl, "Expected invalid form submission");
        }
    }

    @Step("Fill billing data from JSON for key: {objectKey}")
    public void fillBillingData(String objectKey) {
        addressPage.enterFirstName(data.get(objectKey + ".firstName"))
                .enterLastName(data.get(objectKey + ".lastName"))
                .enterCompany(data.get(objectKey + ".company"))
                .enterAddress1(data.get(objectKey + ".address1"))
                .enterAddress2(data.get(objectKey + ".address2"))
                .enterCity(data.get(objectKey + ".city"))
                .enterZipcode(data.get(objectKey + ".postcode"))
                .selectRegion((int) Double.parseDouble(data.get(objectKey + ".state")))
                .clickContinueBtn();
    }

}