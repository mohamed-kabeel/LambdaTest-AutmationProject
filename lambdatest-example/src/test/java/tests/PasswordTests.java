package tests;

import com.kabeel.framework.base.BaseTest;
import flows.LoginFlow;
import org.testng.annotations.*;
import pages.PasswordPage;
import com.kabeel.framework.utils.TestDataReader;

public class PasswordTests extends BaseTest {

    private final TestDataReader data = testData("password");
    PasswordPage passwordPage;

    @BeforeClass
    public void loginAndInitPages() {
        passwordPage = new PasswordPage(driver);
        LoginFlow.loginWithValidUser(driver);
    }

    @BeforeMethod
    public void setupMethod() {
        passwordPage.clickMyAccountBtnBase();
        passwordPage
                .clickPasswrdBtn();
    }

    @Test
    public void testValidData1() {
        fillData("validData");
        passwordPage.verifysuccessifulAlert();
    }

    @Test
    public void testInvalidData1() {
        fillData("invalidData1");
        passwordPage.verifyPasswordError();

    }
    @Test
    public void testInvalidData2() {
        fillData("invalidData2");
        passwordPage.verifyConfirmPasswordError();

    }
    @Test
    public void testInvalidData3() {
        fillData("invalidData3");
        passwordPage.verifyPasswordError();
    }
    @Test
    public void testInvalidData4() {
        fillData("invalidData4");
        passwordPage.verifyPasswordError();
    }
    public void fillData(String object){
      passwordPage
                .enterPassword(data.get(object+".password"))
                .enterConfirmPassword(data.get(object+".confirm"))
                .clickContinueBtn();
    }

}
