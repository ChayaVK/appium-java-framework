package com.qamadeeasy.appium.ch06;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;

public class WaitProblem {

    static AndroidDriver driver;

    static WebElement find(String id) {
        return driver.findElement(AppiumBy.accessibilityId(id));
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123");
            driver.hideKeyboard();
            find("login_button").click();
            Thread.sleep(3000);
            find("menu_button").click();
            Thread.sleep(1000);
            find("menu_forms").click();
            Thread.sleep(1000);

            // The "Load data" button shows a spinner for 3 seconds, then a message
            find("load_data_button").click();
            try {
                find("loaded_message");                     // looks once, straight away
                System.out.println("1. Found the message");
            } catch (NoSuchElementException e) {
                System.out.println("1. Looked straight away: NoSuchElementException");
            }

            Thread.sleep(4000);                             // a fixed pause
            String text = find("loaded_message").getText();
            System.out.println("2. After Thread.sleep(4000): " + text);
        } finally {
            driver.quit();
        }
    }
}
