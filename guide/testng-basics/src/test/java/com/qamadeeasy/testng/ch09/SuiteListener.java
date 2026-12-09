package com.qamadeeasy.testng.ch09;

import org.testng.ISuite;
import org.testng.ISuiteListener;

// #region suite
public class SuiteListener implements ISuiteListener {
    @Override
    public void onStart(ISuite suite) {
        System.out.println("[suite] starting " + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("[suite] finished " + suite.getName());
    }
}
// #endregion
