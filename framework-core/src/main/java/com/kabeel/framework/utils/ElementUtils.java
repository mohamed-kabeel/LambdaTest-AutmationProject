package com.kabeel.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.io.File;
import java.io.IOException;

import static com.kabeel.framework.utils.WaitUtils.waitForClickable;

/** Low-level element helpers (scroll, hover, presence checks). */
public final class ElementUtils {

    private ElementUtils() {
    }

    public static void scrollElement(WebDriver driver, By locator) {
        WebElement element = waitForClickable(driver, locator);
        ((JavascriptExecutor) driver).executeScript(
                "window.scrollTo(0, arguments[0].getBoundingClientRect().top + window.scrollY - 100);", element);
    }

    /** True if the element is present in the DOM right now (does not wait). */
    public static Boolean checkElementVisibility(WebDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /** True if the element is present and displayed right now (does not wait). */
    public static boolean isDisplayed(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public static void hover(WebDriver driver, By locator) {
        new Actions(driver).moveToElement(waitForClickable(driver, locator)).perform();
    }

    public static void jsClick(WebDriver driver, By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(locator));
    }

    public static void takeElementScreenshot(WebDriver driver, By locator, String path) throws IOException {
        File src = driver.findElement(locator).getScreenshotAs(OutputType.FILE);
        org.apache.commons.io.FileUtils.copyFile(src, new File(path));
    }
}
