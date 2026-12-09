package com.qamadeeasy.driver;

import io.appium.java_client.AppiumDriver;

/**
 * Holds one driver per test thread.
 * ThreadLocal means two tests running in parallel each get their own driver
 * and never share one.
 */
public final class DriverManager {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static AppiumDriver getDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                "No driver for this thread. Was the session started in BaseTest?"
            );
        }
        return driver;
    }

    public static void setDriver(AppiumDriver driver) {
        DRIVER.set(driver);
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void quitDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
