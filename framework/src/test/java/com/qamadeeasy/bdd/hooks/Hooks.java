package com.qamadeeasy.bdd.hooks;

import com.qamadeeasy.config.ConfigReader;
import com.qamadeeasy.driver.DriverFactory;
import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.utils.SystemPopups;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.remote.SupportsContextSwitching;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/** Code that runs around every scenario: the Cucumber version of BaseTest. */
public class Hooks {

    private static final Logger LOG = LogManager.getLogger(Hooks.class);

    // #region before
    @Before(order = 0)
    public void freshApp(Scenario scenario) {
        if (!DriverManager.hasDriver()) {
            DriverManager.setDriver(DriverFactory.createDriver()); // the first scenario
        }
        AppiumDriver driver = DriverManager.getDriver();
        if (driver instanceof SupportsContextSwitching ctx) {
            ctx.context("NATIVE_APP");
        }
        SystemPopups.close(driver); // an "isn't responding" pop-up would cover the app
        String appId = ConfigReader.isAndroid()
            ? ConfigReader.get("android.appPackage")
            : ConfigReader.get("ios.bundleId");
        ((InteractsWithApps) driver).terminateApp(appId); // close the app...
        ((InteractsWithApps) driver).activateApp(appId); // ...and open it fresh
        LOG.info("SCENARIO {}", scenario.getName());
    }
    // #endregion

    // #region afterstep
    @AfterStep("@screenshots")
    public void screenshotAfterEveryStep(Scenario scenario) {
        scenario.attach(screenshot(), "image/png", "after step");
    }
    // #endregion

    // #region after
    @After(order = 0)
    public void screenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.hasDriver()) {
            scenario.attach(screenshot(), "image/png", "failure screenshot");
        }
        LOG.info("{} {}", scenario.getStatus(), scenario.getName());
    }

    @AfterAll
    public static void endSession() {
        DriverManager.quitDriver(); // after the last scenario
    }
    // #endregion

    private static byte[] screenshot() {
        TakesScreenshot camera = (TakesScreenshot) DriverManager.getDriver();
        return camera.getScreenshotAs(OutputType.BYTES);
    }
}
