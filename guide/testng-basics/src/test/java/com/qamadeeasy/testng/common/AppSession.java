package com.qamadeeasy.testng.common;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

// #region session
/** Starts an Appium session on Android or iOS. The platform comes from -Dplatform=... */
public final class AppSession {

    private AppSession() {
    }

    public static String platform() {
        return System.getProperty("platform", "android");
    }

    public static AppiumDriver start() {
        try {
            URL server = new URL("http://127.0.0.1:4723");
            if (platform().equals("ios")) {
                XCUITestOptions options = new XCUITestOptions()
                        .setDeviceName("iPhone 16")
                        .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                        .setWdaLaunchTimeout(Duration.ofMinutes(5));
                return new IOSDriver(server, options);
            }
            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName("Android Emulator")
                    .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
            return new AndroidDriver(server, options);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Bad Appium server address", e);
        }
    }

    /** Types into a text box, then closes the keyboard the way each platform needs. */
    public static void type(AppiumDriver driver, WebElement box, String text) {
        if (platform().equals("ios")) {
            box.sendKeys(text + "\n");                       // "\n" presses the Done key
        } else {
            box.sendKeys(text);
            ((HidesKeyboard) driver).hideKeyboard();
        }
    }
}
// #endregion
