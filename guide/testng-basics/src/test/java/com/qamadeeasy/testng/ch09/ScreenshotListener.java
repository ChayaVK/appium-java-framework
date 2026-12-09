package com.qamadeeasy.testng.ch09;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// #region listener
public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[listener] START  " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[listener] PASS   " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String reason = result.getThrowable().getMessage();
        System.out.println("[listener] FAIL   " + result.getName() + ": " + reason);
        Object testClass = result.getInstance();             // the test object that failed
        if (testClass instanceof HasDriver withDriver && withDriver.getDriver() != null) {
            AppiumDriver driver = withDriver.getDriver();
            try {
                Path folder = Files.createDirectories(Path.of("screenshots"));
                Path file = folder.resolve(result.getName() + ".png");
                Files.write(file, driver.getScreenshotAs(OutputType.BYTES));
                System.out.println("[listener] screenshot saved: " + file);
            } catch (IOException e) {
                System.out.println("[listener] no screenshot: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[listener] SKIP   " + result.getName());
    }
}
// #endregion
