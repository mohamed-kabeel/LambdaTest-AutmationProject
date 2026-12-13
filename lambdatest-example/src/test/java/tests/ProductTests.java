package tests;

import com.kabeel.framework.base.BaseTest;
import com.github.javafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.HomePage;
import pages.SpecificProductPage;

public class ProductTests extends BaseTest {
    Faker faker = new Faker();
    SpecificProductPage productPage;

    @BeforeClass
    public void initPages() {
        productPage = new SpecificProductPage(driver);
    }

    @Test(dataProvider = "reviewDataProvider")
    public void testAddingReview(String name, String reviewText, boolean shouldSucceed) {
        new HomePage(driver).clickHomeBtn()
                .clickTopProduct("HTC Touch HD")
                .clickReviewRating()
                .enterReviewName(name)
                .enterReviewText(reviewText)
                .clickWriteReviewBtn();

        if (shouldSucceed) {
            productPage.verifySuccessReview();
        } else {
            productPage.verifyReviewError();
        }
    }

    @Test
    public void changQuantity(){
       int quantity =  new  HomePage(driver)
                .hoverMegMenu()
                .clickSpecificBtn("Mega Menu","Desktop")
                .clickinStock()
                .clickProduct("iPod Nano")
                .clickPlusBtn()
                .getQuanity();
       Assert.assertEquals(quantity,2);
       productPage.enterQuantityText(3);
        Assert.assertEquals(productPage.getQuanity(),3);
        productPage.clickMinusBtn();
        Assert.assertEquals(productPage.getQuanity(),2);
    }
    @Test
    public void testAddToCartFromSpecificPage(){
        new  HomePage(driver)
                .hoverMegMenu()
                .clickSpecificBtn("Mega Menu","Desktop")
                .clickinStock()
                .clickProduct("iPod Nano")
                .clickAddToCartBtn()
                .clickAlertViewCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("route=checkout/cart"));

    }
    @Test
    public void testcompareFromSpecificPage(){
        new  HomePage(driver)
                .hoverMegMenu()
                .clickSpecificBtn("Mega Menu","Desktop")
                .clickinStock()
                .clickProduct("iPod Nano")
                .clickCompareBtn()
                .clickAlertCompareBtn();
        Assert.assertTrue(driver.getCurrentUrl().contains("route=product/compare"));
    }

    @DataProvider(name = "reviewDataProvider")
    public Object[][] reviewDataProvider() {
        return new Object[][]{
                // valid input
                {faker.lorem().characters(10), faker.lorem().characters(40), true},

                // minimum characters
                {faker.lorem().characters(3), faker.lorem().characters(10), false},

                // maximum characters
                {faker.lorem().characters(50), faker.lorem().characters(3000), false},

                // empty fields
                {"", "", false},
        };
    }

}

