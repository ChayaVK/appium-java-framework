package com.qamadeeasy.appium.ch07;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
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

public class IosGestures {

    static IOSDriver driver;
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

    static String elementId(String id) {
        return ((RemoteWebElement) find(id)).getId();
    }

    static void show(String label, String resultId) {
        System.out.println(label + " -> " + find(resultId).getText());
    }

    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath());
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123\n");
            tap("login_button");
            tap("menu_button");
            tap("menu_gestures");

            // 1. Swipe left on the card
            driver.executeScript("mobile: swipe", Map.of(
                    "elementId", elementId("swipe_card"), "direction", "left"));
            show("1. mobile: swipe left", "swipe_result");

            // 2. Touch and hold for 1 second (iOS counts in seconds, not milliseconds)
            driver.executeScript("mobile: touchAndHold", Map.of(
                    "elementId", elementId("long_press_button"), "duration", 1.0));
            show("2. mobile: touchAndHold", "long_press_result");

            // 3. Double tap
            driver.executeScript("mobile: doubleTap", Map.of(
                    "elementId", elementId("double_tap_button")));
            show("3. mobile: doubleTap", "double_tap_result");

            // 4. Drag: press for 0.5 s at the box, then move to the zone's centre
            Rectangle box = find("drag_item").getRect();
            Rectangle zone = find("drop_zone").getRect();
            driver.executeScript("mobile: dragFromToForDuration", Map.of(
                    "duration", 0.5,
                    "fromX", box.x + box.width / 2, "fromY", box.y + box.height / 2,
                    "toX", zone.x + zone.width / 2, "toY", zone.y + zone.height / 2));
            show("4. mobile: dragFromToForDuration", "drop_result");
        } finally {
            driver.quit();
        }
    }
}
