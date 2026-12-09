package com.qamadeeasy.appium.ch03;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;
import java.net.URL;

public class SafeScript {

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            driver.findElement(AppiumBy.accessibilityId("username_input"))
                    .sendKeys("qauser");
            driver.findElement(AppiumBy.accessibilityId("password_input"))
                    .sendKeys("Pass@123");
            driver.hideKeyboard();
            // a typo in the ID: login_buton instead of login_button
            driver.findElement(AppiumBy.accessibilityId("login_buton")).click();
            System.out.println("Logged in");
        } catch (Exception e) {
            System.out.println("Step failed: " + e.getClass().getSimpleName());
        } finally {
            driver.quit();   // runs no matter what
            System.out.println("Session ended");
        }
    }
}
