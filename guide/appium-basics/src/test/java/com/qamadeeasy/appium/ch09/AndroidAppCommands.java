package com.qamadeeasy.appium.ch09;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class AndroidAppCommands {

    static final String APP = "com.qamadeeasy.shop";   // the app's package name
    static AndroidDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    static String text(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(id(id))).getText();
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // 1. Which app and screen is open?
            System.out.println("1. Package: " + driver.getCurrentPackage()
                    + " | Activity: " + driver.currentActivity());
            System.out.println("   Installed: " + driver.isAppInstalled(APP)
                    + " | State: " + driver.queryAppState(APP));

            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123");
            driver.hideKeyboard();
            tap("login_button");
            System.out.println("   Logged in: " + text("product_count"));

            // 2. Send the app to the background for 3 seconds, as if the user pressed Home
            driver.runAppInBackground(Duration.ofSeconds(3));
            System.out.println("2. Back from the background: " + text("product_count"));

            // 3. The Android Back key
            tap("menu_button");
            System.out.println("3. Opened: " + text("screen_title"));
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            System.out.println("   After Back: " + text("product_count"));

            // 4. Turn the phone sideways and back
            driver.rotate(ScreenOrientation.LANDSCAPE);
            System.out.println("4. Orientation: " + driver.getOrientation()
                    + ", still shows: " + text("product_count"));
            driver.rotate(ScreenOrientation.PORTRAIT);

            // 5. Save a screenshot
            File shot = driver.getScreenshotAs(OutputType.FILE);
            Path saved = Path.of("target", "screenshots", "products.png");
            Files.createDirectories(saved.getParent());
            Files.copy(shot.toPath(), saved, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("5. Screenshot saved: " + saved
                    + " (more than 10 KB: " + (Files.size(saved) > 10_000) + ")");

            // 6. The clipboard
            driver.setClipboardText("Pass@123");
            System.out.println("6. Clipboard holds: " + driver.getClipboardText());

            // 7. Close the app completely, then start it again
            driver.terminateApp(APP);
            System.out.println("7. After terminateApp: " + driver.queryAppState(APP));
            driver.activateApp(APP);
            boolean loginShown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    id("login_button"))).isDisplayed();
            System.out.println("   After activateApp: " + driver.queryAppState(APP)
                    + ", login screen shown: " + loginShown);
        } finally {
            driver.quit();
        }
    }
}
