package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.config.ConfigReader;
import flows.LoginFlow;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.CheckoutPage;
import pages.HomePage;
import com.kabeel.framework.utils.TestDataReader;

@Epic("E-Commerce Checkout")
public class CheckoutTests extends BaseTest {

    private final TestDataReader data = testData("billingAddress");
    CheckoutPage checkoutPage;

    @BeforeClass
    public void loginAndInitPages() {
        checkoutPage = new CheckoutPage(driver);
        LoginFlow.loginWithValidUser(driver);
    }

    @BeforeMethod
    public void setupMethod(){
        navigateToCheckoutPage();
    }

    @Feature("Checkout with valid login")
    @Story("User checks out with already logged-in credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Logs in and completes checkout with default billing address")
    @Test
    public void checkoutWithSameLoginData() {

        checkoutPage
                .clickBillingAgreebtn()
                .clickContinueBtn()
                .waitForNextPage();
        Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.url("index.php?route=extension/maza/checkout/confirm"));
    }

    @Feature("Checkout with valid address")
    @Story("User fills in another valid address")
    @Severity(SeverityLevel.CRITICAL)
    @Description("User logs in and fills a different valid billing address")
    @Test
    public void checkoutWithAnothorValid1Address() {

        fillBillingData("validData1");
        checkoutPage
                .clickBillingAgreebtn()
                .clickContinueBtn()
                .waitForNextPage();
        Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.url("index.php?route=extension/maza/checkout/confirm"));
    }

    @Feature("Checkout with valid address")
    @Story("User fills in another valid address")
    @Severity(SeverityLevel.CRITICAL)
    @Description("User logs in and fills another different valid billing address")
    @Test
    public void checkoutWithAnothorValid2Address() {
        fillBillingData("validData2");
        checkoutPage
                .clickBillingAgreebtn()
                .clickContinueBtn()
                .waitForNextPage();
        Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.url("index.php?route=extension/maza/checkout/confirm"));
    }

    @Feature("Checkout with invalid address")
    @Story("User tries invalid billing data")
    @Severity(SeverityLevel.NORMAL)
    @Description("Checks that checkout fails with incomplete billing data")
    @Test
    public void checkoutWithAnothorInValid1Address() {
        fillBillingData("invalidData1");
        checkoutPage
                .clickBillingAgreebtn()
                .clickContinueBtn();
        driver.navigate().refresh();
        Assert.assertNotEquals(driver.getCurrentUrl(), ConfigReader.url("index.php?route=extension/maza/checkout/confirm"));
    }

    @Feature("Checkout with invalid address")
    @Story("User tries another invalid billing data")
    @Severity(SeverityLevel.NORMAL)
    @Description("Checks that checkout fails when fields are missing")
    @Test
    public void checkoutWithAnothorInValid2Address() {
        fillBillingData("invalidData2");
        checkoutPage
                .clickBillingAgreebtn()
                .clickContinueBtn();
        driver.navigate().refresh();
        Assert.assertNotEquals(driver.getCurrentUrl(), ConfigReader.url("index.php?route=extension/maza/checkout/confirm"));
    }
    @Feature("Cart Quantity")
    @Story("User changes quantity in cart")
    @Severity(SeverityLevel.MINOR)
    @Description("User updates the quantity in the shopping cart")
    @Test
    public void changeQuantitye() {
        new CheckoutPage(driver)
                .enterQuantity("3", 1)
                .clickQuantityUpdateBtn(1);
    }

    @Feature("Cart Management")
    @Story("User removes item from cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("User removes item from shopping cart")
    @Test
    public void removeElement() {
        new CheckoutPage(driver)
                .clickRemoveBtn(1);
    }

    @Feature("Product Price Validation")
    @Story("User verifies product pricing")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Checks unit and total price equality for single item")
    @Test
    public void testProductPrices() {
        int unit = (int) Double.parseDouble(new CheckoutPage(driver).getUnitPrice(1).replace("$", ""));
        int total = (int) Double.parseDouble(new CheckoutPage(driver).getTotalPrice(1).replace("$", ""));
        Assert.assertEquals(unit, total);
    }
    @Step("Navigating to checkout page")
    public void navigateToCheckoutPage() {
        new HomePage(driver)
                .clickHomeBtn()
                .clickTopProduct("HTC Touch HD")
                .clickAddToCartBtn()
                .clickViewCartPage()
                .clickCheckoutBtn();
    }
    @Step("Filling billing data for {object}")
    public void fillBillingData(String object) {
        int x = (int) Double.parseDouble(data.get(object + ".state"));
        System.out.println(x);
        checkoutPage
                .clickNewBillingAddressBtn()
                .enterBillingFirstName(data.get(object + ".firstName"))
                .enterBillingLastName(data.get(object + ".lastName"))
                .enterBillingCompany(data.get(object + ".company"))
                .enterBillingAddress1(data.get(object + ".address1"))
                .enterBillingAddress2(data.get(object + ".address2"))
                .enterBillingCity(data.get(object + ".country"))
                .enterBillingPostcode(data.get(object + ".state"))
                .selectBillingState((int) Double.parseDouble(data.get(object + ".country")));
    }
}