package tests;

import com.kabeel.framework.base.BaseTest;
import com.github.javafaker.Faker;
import io.qameta.allure.*;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.BlogPage;
import pages.SpecificBlogPage;
import com.kabeel.framework.utils.TestDataReader;

@Epic("Blog Comments")
@Feature("Submit Comments to Blog Posts")
public class BlogTests extends BaseTest {

    private final TestDataReader data = testData("blogComment");
    SpecificBlogPage specificBlogPage;

    @BeforeClass
    public void initPages() {
        specificBlogPage = new SpecificBlogPage(driver);
    }

    @BeforeMethod
    public void navigateToBlog() {
        specificBlogPage.clickBlogBtn();
    }

    @DataProvider(name = "blogData")
    public Object[][] blogDataProvider() {
        return new Object[][]{
                {"validData", true},
                {"invalidData1", false},
                {"invalidData2", false},
                {"invalidData3", false}
        };
    }

    @Test(dataProvider = "blogData", description = "Submit blog comments with various datasets")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Parameterized Blog Comment Test")
    @Description("Submit blog comment form with valid and invalid data from JSON and assert result accordingly")
    public void testBlogComment(String objectKey, boolean isValid) {
        openFirstPopularBlog();

        // Handle dynamic update
        if ("validData".equals(objectKey)) {
            data.set(objectKey + ".email", new Faker().internet().emailAddress());
        }
        if ("invalidData2".equals(objectKey)) {
            data.set(objectKey + ".comment", new Faker().lorem().characters(1100));
        }

        fillBlogForm(objectKey);

        if (isValid) {
            specificBlogPage.validateSuccessfullComment();
        } else {
            SoftAssert softAssert = new SoftAssert();
            specificBlogPage.validateErrors(softAssert);
        }
    }

    @Step("Fill blog form with data key: {object}")
    public void fillBlogForm(String object) {
        specificBlogPage
                .enterName(data.get(object + ".name"))
                .enterEmail(data.get(object + ".email"))
                .enterComment(data.get(object + ".comment"))
                .clickSubmitBtn();
    }

    @Step("Click on the first popular blog post")
    public void openFirstPopularBlog() {
        new BlogPage(driver).clickMostViewdLink(1);
    }

}

