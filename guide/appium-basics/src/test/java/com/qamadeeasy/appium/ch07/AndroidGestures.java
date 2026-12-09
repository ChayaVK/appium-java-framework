package com.qamadeeasy.appium.ch07;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class AndroidGestures {

    static AndroidDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static WebElement find(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(id(id)));
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    /** The element's ID inside Appium, which the "mobile:" gesture commands need. */
    static String elementId(String id) {
        return ((RemoteWebElement) find(id)).getId();
    }

    static void show(String label, String resultId) {
        System.out.println(label + " -> " + find(resultId).getText());
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123");
            driver.hideKeyboard();
            tap("login_button");
            tap("menu_button");
            tap("menu_gestures");

            // 1. Swipe: move a finger across the card, to the left
            driver.executeScript("mobile: swipeGesture", Map.of(
                    "elementId", elementId("swipe_card"),
                    "direction", "left",
                    "percent", 0.75));
            show("1. swipeGesture left", "swipe_result");

            // 2. Long press: hold the finger down for 1 second
            driver.executeScript("mobile: longClickGesture", Map.of(
                    "elementId", elementId("long_press_button"),
                    "duration", 1000));
            show("2. longClickGesture", "long_press_result");

            // 3. Double tap: two quick taps
            driver.executeScript("mobile: doubleClickGesture", Map.of(
                    "elementId", elementId("double_tap_button")));
            show("3. doubleClickGesture", "double_tap_result");

            // 4. Drag and drop: press the box, move it to the centre of the zone, release
            Rectangle zone = find("drop_zone").getRect();
            driver.executeScript("mobile: dragGesture", Map.of(
                    "elementId", elementId("drag_item"),
                    "endX", zone.x + zone.width / 2,
                    "endY", zone.y + zone.height / 2));
            show("4. dragGesture", "drop_result");
        } finally {
            driver.quit();
        }
    }
}
