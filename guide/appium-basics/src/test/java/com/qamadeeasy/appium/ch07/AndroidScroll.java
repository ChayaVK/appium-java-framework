package com.qamadeeasy.appium.ch07;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class AndroidScroll {

    static AndroidDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    static boolean onScreen(String id) {
        return !driver.findElements(id(id)).isEmpty();
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123");
            driver.hideKeyboard();
            tap("login_button");
            tap("menu_button");
            tap("menu_long_list");
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("list_item_1")));

            // 1. Android only lists what is on the screen
            System.out.println("1. Item 1 found: " + onScreen("list_item_1")
                    + ", Item 30 found: " + onScreen("list_item_30"));

            // 2. UiScrollable: Android scrolls until the item is on the screen
            WebElement item30 = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                    + ".scrollIntoView(new UiSelector().description(\"list_item_30\"))"));
            System.out.println("2. UiScrollable found: " + item30.getText());

            // 3. scrollGesture: scroll one screen at a time until the end
            String list = ((RemoteWebElement) driver.findElement(id("long_list"))).getId();
            int scrolls = 0;
            boolean canScrollMore = true;
            while (canScrollMore && scrolls < 15) {
                canScrollMore = (Boolean) driver.executeScript("mobile: scrollGesture",
                        Map.of("elementId", list, "direction", "down", "percent", 0.8));
                scrolls++;
            }
            System.out.println("3. Scrolled " + scrolls + " time(s), end text: "
                    + driver.findElement(id("end_of_list")).getText());

            // 4. Back to the top: scroll up until the list cannot move any further
            boolean canScrollUp = true;
            for (int i = 0; canScrollUp && i < 15; i++) {
                canScrollUp = (Boolean) driver.executeScript("mobile: scrollGesture",
                        Map.of("elementId", list, "direction", "up", "percent", 1.0));
            }
            System.out.println("4. Back at the top, Item 1 found: "
                    + onScreen("list_item_1"));
        } finally {
            driver.quit();
        }
    }
}
