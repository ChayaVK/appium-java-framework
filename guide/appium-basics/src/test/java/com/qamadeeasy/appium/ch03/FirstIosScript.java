package com.qamadeeasy.appium.ch03;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class FirstIosScript {

    public static void main(String[] args) throws Exception {
        // 1. Capabilities: only this part differs from the Android script
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                .setWdaLaunchTimeout(Duration.ofMinutes(5));   // for the first run

        // 2. Start a session on the iPhone simulator
        IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        System.out.println("Session started: " + driver.getSessionId());

        // 3. The same steps and the same accessibility IDs as on Android
        driver.findElement(AppiumBy.accessibilityId("username_input")).sendKeys("qauser");
        // "\n" at the end presses the keyboard's Done key, which also closes the keyboard
        driver.findElement(AppiumBy.accessibilityId("password_input"))
                .sendKeys("Pass@123\n");
        driver.findElement(AppiumBy.accessibilityId("login_button")).click();

        // 4. Check where we landed
        Thread.sleep(3000);
        WebElement count = driver.findElement(AppiumBy.accessibilityId("product_count"));
        System.out.println("Products screen says: " + count.getText());
        if (count.getText().equals("Showing 10 products")) {
            System.out.println("PASS: login worked");
        } else {
            System.out.println("FAIL: unexpected text " + count.getText());
        }

        // 5. End the session
        driver.quit();
        System.out.println("Session ended");
    }
}
