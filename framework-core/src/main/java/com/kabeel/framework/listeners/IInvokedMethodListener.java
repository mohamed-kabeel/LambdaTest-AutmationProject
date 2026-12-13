package com.kabeel.framework.listeners;

import org.testng.IInvokedMethod;
import org.testng.ITestResult;
import com.kabeel.framework.utils.Log;

/** Logs the start and result of every test method. */
public class IInvokedMethodListener implements org.testng.IInvokedMethodListener {

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            Log.info("TestCase " + testResult.getName() + " started");
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (!method.isTestMethod()) return;
        switch (testResult.getStatus()) {
            case ITestResult.FAILURE -> Log.error("TestCase " + testResult.getName() + " failed: " + testResult.getThrowable());
            case ITestResult.SUCCESS -> Log.info("TestCase " + testResult.getName() + " passed");
            case ITestResult.SKIP -> Log.warn("TestCase " + testResult.getName() + " skipped");
            default -> { }
        }
    }
}
