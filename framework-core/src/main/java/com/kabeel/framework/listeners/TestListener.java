package com.kabeel.framework.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.kabeel.framework.driver.DriverManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.kabeel.framework.utils.ExtentManager;
import com.kabeel.framework.utils.ScreenshotUtils;

/** Extent report entries + a screenshot (Allure and Extent) whenever a test fails. */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
        ExtentTest test = ExtentManager.getExtentReports().createTest(name, result.getMethod().getDescription());
        ExtentManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().pass("Test passed");
        ExtentManager.flush();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        test.fail(result.getThrowable());
        if (DriverManager.hasDriver()) {
            String screenshot = ScreenshotUtils.capture(DriverManager.getDriver(), result.getMethod().getMethodName());
            if (screenshot != null) {
                test.addScreenCaptureFromPath(screenshot);
            }
        }
        ExtentManager.flush();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test == null) {
            test = ExtentManager.getExtentReports().createTest(result.getMethod().getMethodName());
        }
        test.skip(result.getThrowable() == null ? "Skipped" : result.getThrowable().getMessage());
        ExtentManager.flush();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
}
