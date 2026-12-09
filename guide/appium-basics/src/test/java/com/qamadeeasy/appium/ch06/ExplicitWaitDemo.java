package com.qamadeeasy.appium.ch06;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class ExplicitWaitDemo {

    static AndroidDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    /** Waits until the element is on screen and can be tapped, then taps it. */
    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    static String secondsSince(long start) {
        return String.format("%.1f s", (System.currentTimeMillis() - start) / 1000.0);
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
            tap("menu_forms");
            System.out.println("1. Logged in and opened the Forms screen, no Thread.sleep");

            // 2. Wait for the spinner to go away, then for the message
            tap("load_data_button");
            long start = System.currentTimeMillis();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    id("loading_indicator")));
            System.out.println("2. Spinner gone after " + secondsSince(start));
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(id("loaded_message")));
            System.out.println("   " + message.getText());

            // 3. Wait for a text to change
            tap("city_dropdown");
            tap("city_option_Pune");
            wait.until(ExpectedConditions.textToBe(id("selected_city"),
                    "Selected city: Pune"));
            System.out.println("3. " + driver.findElement(id("selected_city")).getText());

            // 4. A wait that gives up: a short wait for something that takes 3 seconds
            tap("load_data_button");
            start = System.currentTimeMillis();
            try {
                new WebDriverWait(driver, Duration.ofSeconds(1))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                id("loaded_message")));
            } catch (TimeoutException e) {
                System.out.println("4. TimeoutException after " + secondsSince(start)
                        + ": the 1-second wait gave up");
            }
        } finally {
            driver.quit();
        }
    }
}
