package com.qamadeeasy.appium.ch06;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class ImplicitWaitDemo {

    static AndroidDriver driver;

    static WebElement find(String id) {
        return driver.findElement(AppiumBy.accessibilityId(id));
    }

    static String secondsSince(long start) {
        return String.format("%.1f s", (System.currentTimeMillis() - start) / 1000.0);
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // One line: every findElement now keeps looking for up to 10 seconds
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123");
            driver.hideKeyboard();
            find("login_button").click();
            find("menu_button").click();   // no sleep: the wait finds it when it appears
            find("menu_forms").click();

            // 1. An element that appears after about 3 seconds
            find("load_data_button").click();
            long start = System.currentTimeMillis();
            String text = find("loaded_message").getText();
            System.out.println("1. " + text + " (found after "
                    + secondsSince(start) + ")");

            // 2. The downside: checking that something is NOT there waits the full time
            start = System.currentTimeMillis();
            List<WebElement> errors =
                    driver.findElements(AppiumBy.accessibilityId("login_error"));
            System.out.println("2. Error messages on screen: " + errors.size()
                    + " (took " + secondsSince(start) + ")");
        } finally {
            driver.quit();
        }
    }
}
