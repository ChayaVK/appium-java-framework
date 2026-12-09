package com.qamadeeasy.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.qamadeeasy.config.ConfigReader;

/**
 * Creates the HTML report (reports/ExtentReport.html)
 * and keeps one report entry per test thread.
 */
public final class ExtentManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentManager() {}

    public static synchronized ExtentReports getExtent() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(
                "reports/ExtentReport.html"
            );
            spark.config().setDocumentTitle("QAMadeEasy Appium Report");
            spark.config().setReportName("QAMadeEasy Shop - Mobile Tests");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Platform", ConfigReader.platform());
            extent.setSystemInfo("Appium server", ConfigReader.get("appium.url"));
        }
        return extent;
    }

    public static void startTest(String name, String description) {
        TEST.set(getExtent().createTest(name, description));
    }

    public static ExtentTest getTest() {
        return TEST.get();
    }

    /** Adds one step line to the current test's report entry, if a test is running. */
    public static void step(String message) {
        ExtentTest test = TEST.get();
        if (test != null) {
            test.info(message);
        }
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
