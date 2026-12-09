package com.qamadeeasy.listeners;

import com.qamadeeasy.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Re-runs a failed test up to "retry.count" times (set in config.properties).
 * Use it to absorb rare device hiccups, not to hide actual bugs: keep the count low.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result) {
        int maxRetries = ConfigReader.getInt("retry.count");
        if (attempts < maxRetries) {
            attempts++;
            return true;
        }
        return false;
    }
}
