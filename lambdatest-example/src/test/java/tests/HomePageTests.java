package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;

public class HomePageTests extends BaseTest {
    HomePage homePage;

    @BeforeClass
    public void initPages() {
        homePage = new HomePage(driver);
    }
    @Test
    public void testCollectionAddToCart(){
        homePage
                .clickHomeBtn()
                .hoverCollectionProduct("Palm Treo Pro")
                .clickCollAdd("Palm Treo Pro")
                .clickAlertViewCart();
        Assert.assertTrue(driver.getCurrentUrl()
                .contains("route=checkout/cart"),"user should be redirect to cart page");
    }
    @Test
    public void testTopProductAddToCart()  {
        //HTC Touch HD
        homePage
                .clickHomeBtn()
                 .hoverTopProduct("iMac")
                .clickTopAdd("iMac")
                .clickAlertViewCart();
        Assert.assertTrue(driver.getCurrentUrl()
                .contains(ConfigReader.url("index.php?route=checkout/cart")),
                "user can't redirect to cart page");
    }
    @Test
    public void testNavigateToBlogAuthor(){
        homePage
                .clickHomeBtn()
                .clickBlogAuthor(1);
        Assert.assertTrue(driver.getCurrentUrl()
                        .contains("route=extension/maza/blog/author&author_id="),
                "user can't redirect to Author page");
    }
    @Test
    public void testNavigatToBlogPage(){
        String blogName = homePage.getBlogName(3);
        homePage
                .clickHomeBtn()
                .clickBlogNameAndLink(3);
        Assert.assertTrue(driver.getCurrentUrl()
                        .contains("route=extension/maza/blog/article&article_id"),
                "user can't redirect to Author page");
        Assert.assertEquals(blogName,new SpecificBlogPage(driver).getBlogName());
    }

    /*@Test
    public void testTopCollction(){
        LoginTests login = new LoginTests();
        login.validLogin(driver);
        new HomePage(driver)
                .clickHomeBtn()
                .clickCollProduct("iPod Nano")
                .clickAddToCartBtn()
                .clickViewCartPage()
                .clickCheckoutBtn()
                .clickBillingAgreebtn()
                .clickContinueBtn()
                .clickConfirmBtn();
    }*/

}
