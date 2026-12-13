package com.kabeel.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static com.kabeel.framework.utils.ElementUtils.hover;
import static com.kabeel.framework.utils.ElementUtils.scrollElement;
import static com.kabeel.framework.utils.WaitUtils.waitForClickable;
import static com.kabeel.framework.utils.WaitUtils.waitForVisible;

/**
 * Wrapped Selenium actions: every action waits for the element first (timeout from config.properties).
 * Page objects use these instead of calling driver.findElement(...).click() directly.
 */
public final class ElementActions {

    private ElementActions() {
    }

    public static void enterText(WebDriver driver, By locator, String text) {
        hover(driver, locator);
        waitForClickable(driver, locator).sendKeys(text);
    }

    public static void clearAndEnterText(WebDriver driver, By locator, String text) {
        WebElement element = waitForClickable(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public static void enterTextAndEnter(WebDriver driver, By locator, String text) {
        hover(driver, locator);
        WebElement element = waitForClickable(driver, locator);
        element.sendKeys(text);
        element.sendKeys(Keys.ENTER);
    }

    public static void selectDropListElement(WebDriver driver, By locator, int index) {
        new Select(waitForVisible(driver, locator)).selectByIndex(index);
    }

    public static void chooseElementFromDropList(WebDriver driver, By locator, String value) {
        new Select(waitForClickable(driver, locator)).selectByValue(value);
    }

    public static void selectByVisibleText(WebDriver driver, By locator, String text) {
        new Select(waitForClickable(driver, locator)).selectByVisibleText(text);
    }

    public static void clearText(WebDriver driver, By locator) {
        hover(driver, locator);
        waitForClickable(driver, locator).clear();
    }

    /** Scrolls the element into view, hovers and clicks. */
    public static void clickButton(WebDriver driver, By locator) {
        scrollElement(driver, locator);
        hover(driver, locator);
        waitForClickable(driver, locator).click();
    }

    /** Same as {@link #clickButton} but without scrolling (for hover menus / product cards). */
    public static void clickButtonWithoutScroll(WebDriver driver, By locator) {
        hover(driver, locator);
        waitForClickable(driver, locator).click();
    }

    public static void clickingCheckBox(WebDriver driver, By locator) {
        driver.findElement(locator).click();
    }

    public static void clickAndMove(WebDriver driver, By locator, int dist) {
        new Actions(driver).clickAndHold(waitForVisible(driver, locator))
                .moveByOffset((int) Math.round(dist * 0.11), 0)
                .release()
                .perform();
    }

    public static List<WebElement> findElements(WebDriver driver, By locator) {
        waitForClickable(driver, locator);
        return driver.findElements(locator);
    }

    public static void enterTextInWebElement(WebDriver driver, WebElement element, String text) {
        element.sendKeys(text);
    }

    public static void clickOnWebElement(WebDriver driver, WebElement element) {
        new Actions(driver).moveToElement(element).perform();
        element.click();
    }

    public static void clearTextInWebElement(WebElement element) {
        element.clear();
    }

    public static String getDataFromElement(WebDriver driver, By locator) {
        return waitForClickable(driver, locator).getText();
    }

    public static String getAttribute(WebDriver driver, By locator, String attribute) {
        return waitForVisible(driver, locator).getDomAttribute(attribute);
    }
}
