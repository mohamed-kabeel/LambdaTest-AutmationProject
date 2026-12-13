package com.kabeel.framework.base;

import com.kabeel.framework.config.ConfigReader;
import com.kabeel.framework.utils.ElementActions;
import com.kabeel.framework.utils.ElementUtils;
import com.kabeel.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import java.util.List;

/**
 * Parent of every page object, for any website.
 * <ul>
 *     <li>{@code T} is the concrete page type, so chained methods return the right page:
 *         {@code class LoginPage extends BasePage<LoginPage>}.</li>
 *     <li>Short helpers that wait before acting: click, type, getText, isDisplayed, select, hover...</li>
 *     <li>A per-page {@link SoftAssert}: verifyXxx() methods add to it and {@link #assertAll()} reports them.</li>
 * </ul>
 * Put a site's shared header/menu in your own {@code SiteBasePage<T> extends BasePage<T>} and extend that.
 */
@SuppressWarnings("unchecked")
public abstract class BasePage<T extends BasePage<T>> {

    protected final WebDriver driver;
    /** Soft assertions collected by this page's verifyXxx() methods. Call {@link #assertAll()} at the end of the test. */
    protected final SoftAssert softAssert = new SoftAssert();

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    /** Opens a path relative to baseUrl, e.g. {@code open("login")}. */
    public T open(String relativePath) {
        driver.get(ConfigReader.url(relativePath));
        return (T) this;
    }

    // ---- Actions (all wait for the element first) ----

    protected void click(By locator) {
        ElementActions.clickButton(driver, locator);
    }

    protected void clickWithoutScroll(By locator) {
        ElementActions.clickButtonWithoutScroll(driver, locator);
    }

    protected void type(By locator, String text) {
        ElementActions.clearAndEnterText(driver, locator, text);
    }

    protected void typeAndEnter(By locator, String text) {
        ElementActions.enterTextAndEnter(driver, locator, text);
    }

    protected void selectByValue(By locator, String value) {
        ElementActions.chooseElementFromDropList(driver, locator, value);
    }

    protected void selectByVisibleText(By locator, String text) {
        ElementActions.selectByVisibleText(driver, locator, text);
    }

    protected void selectByIndex(By locator, int index) {
        ElementActions.selectDropListElement(driver, locator, index);
    }

    protected void hover(By locator) {
        ElementUtils.hover(driver, locator);
    }

    // ---- Reads ----

    protected String getText(By locator) {
        return ElementActions.getDataFromElement(driver, locator);
    }

    protected List<String> getTexts(By locator) {
        return ElementActions.findElements(driver, locator).stream().map(e -> e.getText().trim()).toList();
    }

    protected String getAttribute(By locator, String attribute) {
        return ElementActions.getAttribute(driver, locator, attribute);
    }

    /** Present and displayed right now (no wait). */
    protected boolean isDisplayed(By locator) {
        return ElementUtils.isDisplayed(driver, locator);
    }

    protected void waitForVisible(By locator) {
        WaitUtils.waitForVisible(driver, locator);
    }

    protected void waitForUrlContains(String fragment) {
        WaitUtils.waitForUrlContains(driver, fragment);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }

    /** Fails the test with every soft-assertion error collected by this page. */
    public T assertAll() {
        softAssert.assertAll();
        return (T) this;
    }
}
