package com.qamadeeasy.appium.ch04;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.util.List;

public class ProductButtons {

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
            driver.findElement(AppiumBy.accessibilityId("login_button")).click();
            Thread.sleep(3000);

            // Every "Add to cart" button has an ID that starts with add_to_cart_
            List<WebElement> buttons = driver.findElements(AppiumBy.androidUIAutomator(
                    "new UiSelector().descriptionStartsWith(\"add_to_cart_\")"));
            System.out.println("Add to cart buttons on screen: " + buttons.size());
            for (WebElement b : buttons) {
                System.out.println("  " + b.getAttribute("content-desc"));
            }

            // One product, found by its own ID (product 5 is the first in A to Z order)
            WebElement speaker = driver.findElement(
                    AppiumBy.accessibilityId("product_name_5"));
            System.out.println("Product 5: " + speaker.getText());
        } finally {
            driver.quit();
        }
    }
}
