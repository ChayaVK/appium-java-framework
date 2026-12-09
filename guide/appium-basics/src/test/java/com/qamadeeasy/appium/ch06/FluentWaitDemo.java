package com.qamadeeasy.appium.ch06;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class FluentWaitDemo {

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // You choose: how long, how often, and which errors to ignore
            Wait<AndroidDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(10))
                    .pollingEvery(Duration.ofMillis(500))
                    .ignoring(NoSuchElementException.class)
                    .withMessage("Login did not finish");

            wait.until(d -> d.findElement(AppiumBy.accessibilityId("username_input")))
                    .sendKeys("qauser");
            driver.findElement(AppiumBy.accessibilityId("password_input"))
                    .sendKeys("Pass@123");
            driver.hideKeyboard();
            driver.findElement(AppiumBy.accessibilityId("login_button")).click();

            // Your own condition: keep checking until the product count text is shown
            int[] checks = {0};
            String count = wait.until(d -> {
                checks[0]++;
                String text = d.findElement(AppiumBy.accessibilityId("product_count"))
                        .getText();
                return text.isEmpty() ? null : text;   // null = "not yet, check again"
            });
            System.out.println("Products screen: " + count
                    + " (checked " + checks[0] + " time(s))");
        } finally {
            driver.quit();
        }
    }
}
