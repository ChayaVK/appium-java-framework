package com.qamadeeasy.utils;

import com.qamadeeasy.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * Android sometimes shows a system pop-up such as "Pixel Launcher isn't responding",
 * especially on slow emulators. It covers the app, so every locator fails.
 */
public final class SystemPopups {

    private SystemPopups() {}

    /**
     * If such a pop-up is open, taps its "Wait" button. findElements returns an empty
     * list (no error) when there is none, so this costs nothing on a healthy device.
     */
    public static void close(AppiumDriver driver) {
        if (!ConfigReader.isAndroid()) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            List<WebElement> waitButtons = driver.findElements(By.id("android:id/aerr_wait"));
            if (waitButtons.isEmpty()) {
                return;
            }
            waitButtons.get(0).click();
        }
    }
}
