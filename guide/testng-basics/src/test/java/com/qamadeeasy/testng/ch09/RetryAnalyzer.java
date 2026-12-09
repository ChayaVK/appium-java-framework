package com.qamadeeasy.testng.ch09;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

// #region retry
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int MAX_RETRIES = 2;
    private int attempt = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (attempt < MAX_RETRIES) {
            attempt++;
            System.out.println("[retry] " + result.getName() + " failed, retry "
                    + attempt + " of " + MAX_RETRIES);
            return true;                    // true = run the test again
        }
        return false;                       // give up: the failure stands
    }
}
// #endregion
