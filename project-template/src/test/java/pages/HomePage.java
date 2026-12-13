package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Example page object. Replace the locators and actions with your site's. */
public class HomePage extends SiteBasePage<HomePage> {

    private final By heading = By.tagName("h1");
    private final By moreInfoLink = By.cssSelector("a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getText(heading);
    }

    @Step("Click the 'More information' link")
    public HomePage clickMoreInfo() {
        click(moreInfoLink);
        return this;
    }
}
