package com.qamadeeasy.driver;

import com.qamadeeasy.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Creates an AndroidDriver or an IOSDriver, depending on the "platform" setting.
 * Each option below becomes a capability that tells the Appium server
 * which device and app to use.
 */
public final class DriverFactory {

    private static final Logger LOG = LogManager.getLogger(DriverFactory.class);

    private DriverFactory() {}

    // #region create
    public static AppiumDriver createDriver() {
        URL server = serverUrl();
        if (ConfigReader.isAndroid()) {
            LOG.info("Starting an Android session on {}", server);
            return new AndroidDriver(server, androidOptions());
        }
        if (ConfigReader.isIOS()) {
            LOG.info("Starting an iOS session on {}", server);
            return new IOSDriver(server, iosOptions());
        }
        throw new IllegalArgumentException(
            "platform must be android or ios, but was: " + ConfigReader.platform()
        );
    }
    // #endregion

    // #region android
    static UiAutomator2Options androidOptions() {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName(ConfigReader.get("android.deviceName"))
            .setApp(appPath(ConfigReader.get("android.app")))
            .setAppPackage(ConfigReader.get("android.appPackage"))
            .setAppActivity(ConfigReader.get("android.appActivity"))
            .setAutoGrantPermissions(true)
            .setSystemPort(ConfigReader.getInt("android.systemPort"))
            .setNewCommandTimeout(Duration.ofSeconds(120))
            .setAdbExecTimeout(Duration.ofSeconds(60));
        String udid = ConfigReader.get("android.udid");
        if (!udid.isEmpty()) {
            options.setUdid(udid);
        }
        // Port for Chromedriver, which drives the web view; parallel devices need their own
        String chromedriverPort = ConfigReader.get("android.chromedriverPort");
        if (!chromedriverPort.isEmpty()) {
            options.setChromedriverPort(Integer.parseInt(chromedriverPort));
        }
        return options;
    }
    // #endregion

    // #region ios
    static XCUITestOptions iosOptions() {
        XCUITestOptions options = new XCUITestOptions()
            .setDeviceName(ConfigReader.get("ios.deviceName"))
            .setApp(appPath(ConfigReader.get("ios.app")))
            .setBundleId(ConfigReader.get("ios.bundleId"))
            .setWdaLocalPort(ConfigReader.getInt("ios.wdaLocalPort"))
            // The first iOS run builds WebDriverAgent, which can take a few minutes
            .setWdaLaunchTimeout(Duration.ofMinutes(5))
            .setNewCommandTimeout(Duration.ofSeconds(120));
        // More time and more tries to connect to web views (used by WebViewTests)
        options.amend("appium:webviewConnectTimeout", 20000);
        options.amend("appium:webviewConnectRetries", 20);
        // On newer iOS versions the web page can be listed under a WebKit process
        // name instead of the app's bundle ID; "*" tells Appium to look at every
        // app's web pages (fine on a test device).
        options.amend("appium:additionalWebviewBundleIds", List.of("*"));
        String version = ConfigReader.get("ios.platformVersion");
        if (!version.isEmpty()) {
            options.setPlatformVersion(version);
        }
        String udid = ConfigReader.get("ios.udid");
        if (!udid.isEmpty()) {
            options.setUdid(udid);
        }
        return options;
    }
    // #endregion

    // #region app
    /**
     * Turns "apps/QAMadeEasyShop.apk" into a full path, so Appium can find the file.
     * An app already uploaded to a cloud device farm (for example "bs://1a2b3c")
     * or a download link is passed on unchanged.
     */
    private static String appPath(String path) {
        if (path.contains("://")) {
            return path;
        }
        File file = new File(path);
        if (!file.exists()) {
            throw new IllegalStateException(
                "App file not found: " +
                    file.getAbsolutePath() +
                    ". Put the app in the apps folder or pass its path with -D" +
                    ConfigReader.platform() +
                    ".app=..."
            );
        }
        return file.getAbsolutePath();
    }
    // #endregion

    private static URL serverUrl() {
        try {
            return URI.create(ConfigReader.get("appium.url")).toURL();
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(
                "appium.url is not a valid URL: " + ConfigReader.get("appium.url"),
                e
            );
        }
    }
}
