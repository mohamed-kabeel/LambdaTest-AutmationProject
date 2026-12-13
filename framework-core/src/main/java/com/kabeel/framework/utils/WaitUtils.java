package com.kabeel.framework.utils;

import com.kabeel.framework.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Wait helpers. Default timeout and polling come from config.properties (timeout / polling). */
public final class WaitUtils {

    private WaitUtils() {
    }

    /** Default timeout in milliseconds, from config ({@code timeout} is in seconds). */
    public static int defaultTimeoutMillis() {
        return ConfigReader.timeoutSeconds() * 1000;
    }

    public static FluentWait<WebDriver> fluentWait(WebDriver driver) {
        return fluentWait(driver, null, defaultTimeoutMillis());
    }

    /**
     * @param locator only used in the timeout message (may be null)
     * @param time    timeout in milliseconds
     */
    public static FluentWait<WebDriver> fluentWait(WebDriver driver, By locator, int time) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofMillis(time))
                .pollingEvery(Duration.ofMillis(ConfigReader.pollingMillis()))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Timed out waiting for element: " + locator);
    }

    public static WebDriverWait explicitWait(WebDriver driver, int timeMillis) {
        return new WebDriverWait(driver, Duration.ofMillis(timeMillis));
    }

    public static WebElement waitForVisible(WebDriver driver, By locator) {
        return fluentWait(driver, locator, defaultTimeoutMillis()).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        return fluentWait(driver, locator, defaultTimeoutMillis()).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForUrlContains(WebDriver driver, String fragment) {
        return fluentWait(driver, null, defaultTimeoutMillis()).until(ExpectedConditions.urlContains(fragment));
    }
}
