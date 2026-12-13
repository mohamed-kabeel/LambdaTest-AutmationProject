package com.kabeel.framework.driver;

import com.kabeel.framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import com.kabeel.framework.utils.Log;

/**
 * Holds one {@link WebDriver} per thread so tests can run in parallel safely.
 * Tests should not call this directly: {@code BaseTest} creates and quits the driver.
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    /** Creates a driver for the browser in config ({@code -Dbrowser=...} wins). */
    public static WebDriver createDriver() {
        return createDriver(ConfigReader.browser());
    }

    public static WebDriver createDriver(String browser) {
        quitDriver();
        Log.info("Starting browser: " + browser + (ConfigReader.headless() ? " (headless)" : ""));
        WebDriver driver = BrowserFactory.create(browser);
        if (ConfigReader.maximize() && !ConfigReader.headless()) {
            driver.manage().window().maximize();
        }
        DRIVER.set(driver);
        return driver;
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("No WebDriver for this thread. Does the test class extend BaseTest?");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
