package pages;

import com.kabeel.framework.base.BasePage;
import org.openqa.selenium.WebDriver;

/**
 * Put the parts shared by every page of YOUR site here (header, menu, search box, footer...).
 * Every page of the site extends this, so header actions are written once.
 */
@SuppressWarnings("unchecked")
public abstract class SiteBasePage<T extends SiteBasePage<T>> extends BasePage<T> {

    protected SiteBasePage(WebDriver driver) {
        super(driver);
    }
}
