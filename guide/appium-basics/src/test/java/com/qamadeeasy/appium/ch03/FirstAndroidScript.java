package com.qamadeeasy.appium.ch03;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;

public class FirstAndroidScript {

    public static void main(String[] args) throws Exception {
        // 1. Capabilities: which driver, which device, which app
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());

        // 2. Start a session: Appium installs the app on the emulator and opens it
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        System.out.println("Session started: " + driver.getSessionId());

        // 3. Type the username and password, then tap Login
        driver.findElement(AppiumBy.accessibilityId("username_input")).sendKeys("qauser");
        driver.findElement(AppiumBy.accessibilityId("password_input")).sendKeys("Pass@123");
        driver.hideKeyboard();   // close the on-screen keyboard so it doesn't cover the Login button
        driver.findElement(AppiumBy.accessibilityId("login_button")).click();

        // 4. Check where we landed
        Thread.sleep(3000);   // a fixed pause for now; Chapter 7 replaces it with a proper wait
        WebElement count = driver.findElement(AppiumBy.accessibilityId("product_count"));
        System.out.println("Products screen says: " + count.getText());
        if (count.getText().equals("Showing 10 products")) {
            System.out.println("PASS: login worked");
        } else {
            System.out.println("FAIL: unexpected text " + count.getText());
        }

        // 5. End the session: Appium closes the app
        driver.quit();
        System.out.println("Session ended");
    }
}
