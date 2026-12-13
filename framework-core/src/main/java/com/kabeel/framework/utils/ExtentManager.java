package com.kabeel.framework.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.kabeel.framework.config.ConfigReader;

import java.nio.file.Paths;

/** Extent HTML report at test-outputs/reports/index.html (one ExtentTest per thread). */
public final class ExtentManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentManager() {
    }

    public static synchronized ExtentReports getExtentReports() {
        if (extent == null) {
            String path = Paths.get(ConfigReader.outputDir(), "reports", "index.html").toString();
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName(ConfigReader.reportName());
            reporter.config().setDocumentTitle(ConfigReader.reportName());
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            if (!ConfigReader.tester().isBlank()) extent.setSystemInfo("Tester", ConfigReader.tester());
            extent.setSystemInfo("Browser", ConfigReader.browser());
            extent.setSystemInfo("Base URL", ConfigReader.baseUrl());
        }
        return extent;
    }

    public static void setTest(ExtentTest extentTest) {
        TEST.set(extentTest);
    }

    public static ExtentTest getTest() {
        return TEST.get();
    }

    public static void removeTest() {
        TEST.remove();
    }

    public static synchronized void flush() {
        if (extent != null) extent.flush();
    }
}
