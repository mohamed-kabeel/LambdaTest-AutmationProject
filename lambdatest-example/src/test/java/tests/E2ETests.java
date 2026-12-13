package tests;

import com.kabeel.framework.base.BaseTest;
import flows.LoginFlow;
import org.testng.annotations.*;
import pages.HomePage;

public class E2ETests extends BaseTest {

    @Test
    public void e2dTest(){

        LoginFlow.loginWithValidUser(driver);
        new HomePage(driver)
                .clickHomeBtn()
                .clickTopProduct("HTC Touch HD")
                .clickAddToCartBtn()
                .clickViewCartPage()
                .clickCheckoutBtn()
                .clickBillingAgreebtn()
                .clickContinueBtn()
                .clickConfirmBtn();
    }
}
