package tests;

import com.kabeel.framework.base.BaseTest;
import com.github.javafaker.Faker;
import com.kabeel.framework.config.ConfigReader;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.SignUpPage;
import com.kabeel.framework.utils.TestDataReader;

public class SignUpTests extends BaseTest {

    private final TestDataReader data = testData("signUp");

    @Test(dataProvider = "validSignUpData")
    public void validSignUpTest(String dataKey) {
        //if (dataKey.equals("validData1")) {
            data.set(dataKey + ".email", new Faker().internet().emailAddress());
       // }
        fillData(dataKey);
        Assert.assertEquals(driver.getCurrentUrl(),
                ConfigReader.url("index.php?route=account/success"));
    }

    @Test(dataProvider = "invalidSignUpData")
    public void invalidSignUpTest(String dataKey) {
        fillData(dataKey);
        assestErrorMesgs();

    }
    @Test(dataProvider = "validSignUpData")
    public void signUpWithExistingEmail(String dataKey) {
        fillData(dataKey);
        Assert.assertNotEquals(driver.getCurrentUrl(),
                ConfigReader.url("index.php?route=account/success"));
    }
    @AfterMethod(alwaysRun = true)
    public void logout() {
        clearCookies();
    }
    @DataProvider(name = "validSignUpData")
    public Object[][] validData() {
        return new Object[][]{{"validData1"}, {"validData2"}};

    }
    @DataProvider(name = "invalidSignUpData")
    public Object[][] invalidData() {
        return new Object[][]{{"invalidData1"}, {"invalidData2"}, {"invalidData3"}, {"invalidData4"}};
    }

    public void fillData(String object) {
        new SignUpPage(driver)
                .clickMyAccountBtnBase()
                .clickRegisterBtn()
                .enterFirstName(data.get(object + ".firstName"))
                .enterLastName(data.get(object + ".lastName"))
                .enterEmail(data.get(object + ".email"))
                .enterTelphone(data.get(object + ".telephone"))
                .enterPassword(data.get(object + ".password"))
                .enterConfirmPassword(data.get(object + ".confirmPassword"))
                .clickInputAgree()
                .clickContinueBtn();
    }

    public void assestErrorMesgs() {
        new SignUpPage(driver)
                .verifyEmailError()
                .verifyPasswordError()
                .verifyFirstNameError()
                .verifyLastNameError()
                .verifyTelphoneError()
                .assertAll();
    }
}

