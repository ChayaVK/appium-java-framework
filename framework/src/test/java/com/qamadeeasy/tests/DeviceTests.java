package com.qamadeeasy.tests;

import com.qamadeeasy.config.ConfigReader;
import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.pages.LoginPage;
import com.qamadeeasy.utils.ScreenshotUtil;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

/** App and device commands: background, app state, screenshots, page source. */
public class DeviceTests extends BaseTest {

    private String appId() {
        return ConfigReader.isAndroid()
            ? ConfigReader.get("android.appPackage")
            : ConfigReader.get("ios.bundleId");
    }

    @Test(
        groups = { "regression" },
        description = "App comes back to the foreground after a short time in background"
    )
    public void appReturnsFromBackground() {
        Assert.assertTrue(new LoginPage().isOpen());
        InteractsWithApps apps = (InteractsWithApps) DriverManager.getDriver();
        apps.runAppInBackground(Duration.ofSeconds(3));
        Assert.assertEquals(
            apps.queryAppState(appId()),
            ApplicationState.RUNNING_IN_FOREGROUND
        );
        Assert.assertTrue(
            new LoginPage().isOpen(),
            "Login screen not shown after returning from the background"
        );
    }

    @Test(
        groups = { "regression" },
        description = "Terminate stops the app; activate starts it again"
    )
    public void terminateAndActivate() {
        InteractsWithApps apps = (InteractsWithApps) DriverManager.getDriver();
        apps.terminateApp(appId());
        Assert.assertEquals(apps.queryAppState(appId()), ApplicationState.NOT_RUNNING);
        apps.activateApp(appId());
        Assert.assertTrue(new LoginPage().isOpen(), "App did not start again");
    }

    @Test(groups = { "regression" }, description = "A screenshot is saved as a PNG file")
    public void screenshotIsSaved() throws Exception {
        Assert.assertTrue(new LoginPage().isOpen());
        Path file = ScreenshotUtil.saveAsFile("screenshotIsSaved");
        Assert.assertTrue(Files.size(file) > 1000, "Screenshot file is too small");
    }

    @Test(
        groups = { "regression" },
        description = "The page source lists the automation IDs on the screen"
    )
    public void pageSourceShowsAutomationIds() {
        Assert.assertTrue(new LoginPage().isOpen());
        String source = DriverManager.getDriver().getPageSource();
        Assert.assertTrue(
            source.contains("login_button"),
            "login_button not found in the page source"
        );
    }

    @Test(
        groups = { "regression" },
        description = "Android only: the current activity is the app's main activity"
    )
    public void androidCurrentActivity() {
        runOnlyOn("android");
        Assert.assertTrue(new LoginPage().isOpen());
        AndroidDriver android = (AndroidDriver) DriverManager.getDriver();
        Assert.assertEquals(android.getCurrentPackage(), "com.qamadeeasy.shop");
        Assert.assertTrue(
            android.currentActivity().endsWith("MainActivity"),
            "Activity was " + android.currentActivity()
        );
    }

    @Test(
        groups = { "regression" },
        description = "iOS only: the active app is the QAMadeEasy Shop"
    )
    @SuppressWarnings("unchecked")
    public void iosActiveAppInfo() {
        runOnlyOn("ios");
        Assert.assertTrue(new LoginPage().isOpen());
        Map<String, Object> info = (Map<
            String,
            Object
        >) DriverManager.getDriver().executeScript("mobile: activeAppInfo");
        Assert.assertEquals(info.get("bundleId"), "com.qamadeeasy.shop");
    }
}
