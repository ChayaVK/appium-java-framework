package com.qamadeeasy.tests;

import com.qamadeeasy.config.ConfigReader;
import com.qamadeeasy.driver.DriverFactory;
import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.pages.LoginPage;
import com.qamadeeasy.pages.ProductsPage;
import com.qamadeeasy.utils.SystemPopups;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * Every test class extends this class.
 * - Before the class: start one Appium session (opens the app on the device).
 * - Before each test: restart the app, so every test starts from the login screen
 *   with an empty cart.
 * - After the class: end the session.
 */
public abstract class BaseTest {

    // #region session
    /**
     * The optional parameters come from testng.xml in a parallel run, where each
     * <test> block names its own device. In a normal run they are empty,
     * so config.properties is used.
     */
    @BeforeClass(alwaysRun = true)
    @Parameters(
        {
            "platform", "deviceName", "udid", "systemPort", "chromedriverPort",
            "wdaLocalPort",
        }
    )
    public void startSession(
        @Optional("") String platform,
        @Optional("") String deviceName,
        @Optional("") String udid,
        @Optional("") String systemPort,
        @Optional("") String chromedriverPort,
        @Optional("") String wdaLocalPort
    ) {
        ConfigReader.setForThisThread("platform", platform);
        String p = ConfigReader.platform();
        ConfigReader.setForThisThread(p + ".deviceName", deviceName);
        ConfigReader.setForThisThread(p + ".udid", udid);
        ConfigReader.setForThisThread("android.systemPort", systemPort);
        ConfigReader.setForThisThread("android.chromedriverPort", chromedriverPort);
        ConfigReader.setForThisThread("ios.wdaLocalPort", wdaLocalPort);
        if (!DriverManager.hasDriver()) {
            DriverManager.setDriver(DriverFactory.createDriver());
        }
    }
    // #endregion

    // #region restart
    @BeforeMethod(alwaysRun = true)
    public void restartApp() {
        AppiumDriver driver = DriverManager.getDriver();
        // Close any web view context left by an earlier test, then restart the app
        if (driver instanceof SupportsContextSwitching ctx) {
            if (!"NATIVE_APP".equals(ctx.getContext())) {
                ctx.context("NATIVE_APP");
            }
        }
        SystemPopups.close(driver); // an "isn't responding" pop-up would cover the app
        String appId = ConfigReader.isAndroid()
            ? ConfigReader.get("android.appPackage")
            : ConfigReader.get("ios.bundleId");
        ((InteractsWithApps) driver).terminateApp(appId);
        ((InteractsWithApps) driver).activateApp(appId);
    }
    // #endregion

    // #region helpers
    @AfterClass(alwaysRun = true)
    public void endSession() {
        DriverManager.quitDriver();
    }

    /** Logs in with the practice account and returns the products screen. */
    protected ProductsPage loginAsQaUser() {
        LoginPage login = new LoginPage();
        Assert.assertTrue(login.isOpen(), "Login screen did not open");
        ProductsPage products = login.loginAs(
            ConfigReader.get("app.username"),
            ConfigReader.get("app.password")
        );
        Assert.assertTrue(products.isOpen(), "Products screen did not open after login");
        return products;
    }

    /** Skips a test that only makes sense on one platform. */
    protected void runOnlyOn(String platform) {
        if (!platform.equalsIgnoreCase(ConfigReader.platform())) {
            throw new SkipException("This test runs only on " + platform);
        }
    }
    // #endregion
}
