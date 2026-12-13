package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** SauceDemo inventory page, shown after a successful login. */
public class ProductsPage extends SiteBasePage<ProductsPage> {

    private final By pageTitle = By.cssSelector("[data-test='title']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage waitUntilLoaded() {
        waitForUrlContains("inventory.html");
        return this;
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }
}
