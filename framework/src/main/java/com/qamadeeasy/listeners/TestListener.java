package com.qamadeeasy.listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.reports.ExtentManager;
import com.qamadeeasy.utils.ScreenshotUtil;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Listens to every test: writes the result to the HTML report and the log,
 * and attaches a screenshot when a test fails.
 */
public class TestListener implements ITestListener {

    private static final Logger LOG = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String name =
            result.getTestClass().getRealClass().getSimpleName() +
            " - " +
            result.getMethod().getMethodName();
        ExtentManager.startTest(name, result.getMethod().getDescription());
        LOG.info("START  {}", name);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().pass("Test passed");
        LOG.info("PASS   {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOG.error(
            "FAIL   {}: {}",
            result.getMethod().getMethodName(),
            result.getThrowable().getMessage()
        );
        if (DriverManager.hasDriver()) {
            try {
                ScreenshotUtil.saveAsFile(result.getMethod().getMethodName());
                savePageSource(result.getMethod().getMethodName());
                ExtentManager.getTest().fail(
                    result.getThrowable(),
                    MediaEntityBuilder.createScreenCaptureFromBase64String(
                        ScreenshotUtil.asBase64()
                    ).build()
                );
                return;
            } catch (Exception e) {
                LOG.warn("Could not take a screenshot: {}", e.getMessage());
            }
        }
        ExtentManager.getTest().fail(result.getThrowable());
    }

    /**
     * Saves the screen's element tree next to the screenshot; it shows exactly what Appium
     * could see.
     */
    private void savePageSource(String testName) {
        try {
            String source = DriverManager.getDriver().getPageSource();
            Path folder = Path.of("screenshots");
            Files.createDirectories(folder);
            Files.writeString(folder.resolve(testName + "_page_source.xml"), source);
            if (Boolean.getBoolean("print.pagesource")) {
                LOG.error(
                    "Page source at failure:\n{}",
                    source.length() > 60000 ? source.substring(0, 60000) : source
                );
            }
        } catch (Exception e) {
            LOG.warn("Could not save the page source: {}", e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (ExtentManager.getTest() == null) {
            ExtentManager.startTest(
                result.getMethod().getMethodName(),
                result.getMethod().getDescription()
            );
        }
        String reason =
            result.getThrowable() == null ? "Skipped" : result.getThrowable().getMessage();
        ExtentManager.getTest().skip(reason);
        LOG.info("SKIP   {}: {}", result.getMethod().getMethodName(), reason);
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
}
