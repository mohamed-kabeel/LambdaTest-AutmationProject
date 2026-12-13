package com.kabeel.framework.base;

import com.kabeel.framework.config.ConfigReader;
import com.kabeel.framework.driver.DriverManager;
import com.kabeel.framework.listeners.IInvokedMethodListener;
import com.kabeel.framework.listeners.SuiteListener;
import com.kabeel.framework.listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import com.kabeel.framework.utils.FileUtilsCustom;
import com.kabeel.framework.utils.Log;
import com.kabeel.framework.utils.ScreenRecorderUtils;
import com.kabeel.framework.utils.TestDataReader;
import com.kabeel.framework.utils.VideoUtils;

import java.nio.file.Paths;

/**
 * Parent of every test class, for any website. It does all the set-up and tear-down, so a test class only contains tests.
 * <ul>
 *     <li>{@code @BeforeClass}: starts the browser from config (one browser per test class), starts screen recording.</li>
 *     <li>{@code @BeforeMethod}: opens {@code baseUrl}, so every test starts from the home page.</li>
 *     <li>{@code @AfterClass}: stops recording, builds the video, quits the browser.</li>
 *     <li>Listeners (logging, screenshot on failure, Allure + Extent reports) are attached here,
 *         so they work when you run one class from the IDE too.</li>
 * </ul>
 * A subclass can add its own {@code @BeforeClass}/{@code @BeforeMethod}; TestNG runs this class's first.
 */
@Listeners({SuiteListener.class, IInvokedMethodListener.class, TestListener.class})
public abstract class BaseTest {

    protected WebDriver driver;
    private ScreenRecorderUtils.ScreenRecorder recorder;

    @BeforeClass(alwaysRun = true)
    public void baseSetUp() {
        driver = DriverManager.createDriver();
        if (ConfigReader.recordVideo()) {
            recorder = ScreenRecorderUtils.start(driver, recordingName());
        }
        Log.info("===== Starting " + getClass().getSimpleName() + " =====");
    }

    @BeforeMethod
    public void openBaseUrl() {
        driver.get(ConfigReader.baseUrl());
    }

    @AfterClass(alwaysRun = true)
    public void baseTearDown() {
        try {
            if (recorder != null) {
                ScreenRecorderUtils.stop(recorder);
                VideoUtils.convertImagesToVideo(recordingName());
                FileUtilsCustom.deleteFolderCompletely(Paths.get(ScreenRecorderUtils.recordsDir(), recordingName()).toString());
            }
        } finally {
            DriverManager.quitDriver();
            Log.info("===== Finished " + getClass().getSimpleName() + " =====");
        }
    }

    // ------------------------------------------------------------------
    // Helpers available to every test
    // ------------------------------------------------------------------

    /** Name of the video file in test-outputs/screen-records (defaults to the class name). */
    protected String recordingName() {
        return getClass().getSimpleName();
    }

    /** Test data from src/test/resources/testdata/&lt;fileName&gt;.json */
    protected TestDataReader testData(String fileName) {
        return new TestDataReader(fileName);
    }

    /** Opens a path relative to baseUrl, e.g. {@code open("login")}. */
    protected void open(String relativePath) {
        driver.get(ConfigReader.url(relativePath));
    }

    /** Logs out by clearing cookies. Use in an {@code @AfterMethod} of classes that must start each test logged out. */
    protected void clearCookies() {
        if (driver != null) driver.manage().deleteAllCookies();
    }
}
