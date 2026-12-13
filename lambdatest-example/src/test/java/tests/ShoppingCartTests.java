package tests;

import com.kabeel.framework.base.BaseTest;
import flows.LoginFlow;
import io.qameta.allure.*;
import org.testng.annotations.*;
import pages.HomePage;
import pages.ShoppingCartPage;

@Epic("E-Commerce")
@Feature("Shopping Cart Management")
public class ShoppingCartTests extends BaseTest {
    ShoppingCartPage cartPage;

    @BeforeClass
    public void loginAndInitPages() {
        LoginFlow.loginWithValidUser(driver);
        cartPage = new ShoppingCartPage(driver);
    }

    @BeforeMethod
    public void setupMethod(){
        new HomePage(driver)
                .clickHomeBtn()
                .clickTopProduct("HTC Touch HD")
                .clickAddToCartBtn()
                .clickViewCartPage();
    }
    @Test(description = "Change quantity of an item in the cart",priority = 2)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that the user can change the quantity of a product in the shopping cart")
    public void changeQuantity() {
        cartPage.enterQuantity("3", 1)
                .clickQuantityUpdateBtn(1)
                .validateQuantityUpdate();
    }

    @Test(description = "Remove item from the cart",priority = 1)
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the user can remove a product from the shopping cart")
    public void removeElement()  {

        cartPage.clickRemoveBtn(1)
                .validateRemovingElement();
    }

    @Test(description = "Validate price for all products in the cart",priority = 3)
    @Severity(SeverityLevel.MINOR)
    @Description("Check that each product in the cart displays a valid price")
    public void testProductPrices() {
        int productCount = cartPage.getNumberOfProducts();
        for (int i = 1; i <= productCount; i++) {
            cartPage.validateElementPrice(i);
        }
    }

}

