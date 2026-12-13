package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import config.ConfigReader;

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
            reporter.config().setReportName("Automation Report");
            reporter.config().setDocumentTitle("Test Report");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Mohamed Kabeel");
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
