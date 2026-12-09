package com.qamadeeasy.testng.ch09;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryTest {

    private int calls = 0;

    // #region flaky
    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void flakyOnFirstTry() {
        calls++;
        System.out.println("flakyOnFirstTry: attempt " + calls);
        Assert.assertTrue(calls >= 2, "Fails the first time only");
    }
    // #endregion
}
