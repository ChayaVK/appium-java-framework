package com.qamadeeasy.appium.ch09;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.appmanagement.ApplicationState;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class IosAppCommands {

    static final String APP = "com.qamadeeasy.shop";   // the app's bundle ID
    static IOSDriver driver;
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

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath());
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // 1. Which app is open?
            Map<String, Object> info =
                    (Map<String, Object>) driver.executeScript("mobile: activeAppInfo");
            System.out.println("1. Bundle ID: " + info.get("bundleId")
                    + " | State: " + driver.queryAppState(APP));

            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123\n");
            tap("login_button");
            System.out.println("   Logged in: " + text("product_count"));

            // 2. Background for 3 seconds
            driver.runAppInBackground(Duration.ofSeconds(3));
            System.out.println("2. Back from the background: " + text("product_count"));

            // 3. iPhones have no Back key: press the Home button, then bring the app back
            driver.executeScript("mobile: pressButton", Map.of("name", "home"));
            // The app takes a moment to leave the screen, so wait for its state to change
            ApplicationState state = wait.until(d -> {
                ApplicationState now = driver.queryAppState(APP);
                return now == ApplicationState.RUNNING_IN_FOREGROUND ? null : now;
            });
            System.out.println("3. After Home: " + state);
            driver.activateApp(APP);
            System.out.println("   After activateApp: " + text("product_count"));

            // 4. Rotate
            driver.rotate(ScreenOrientation.LANDSCAPE);
            System.out.println("4. Orientation: " + driver.getOrientation());
            driver.rotate(ScreenOrientation.PORTRAIT);

            // 5. Screenshot as bytes
            byte[] png = driver.getScreenshotAs(OutputType.BYTES);
            System.out.println("5. Screenshot taken (more than 10 KB: "
                    + (png.length > 10_000) + ")");

            // 6. Clipboard
            driver.setClipboardText("Pass@123");
            System.out.println("6. Clipboard holds: " + driver.getClipboardText());

            // 7. Terminate and start again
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
