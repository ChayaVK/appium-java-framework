package com.qamadeeasy.appium.ch05;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;

public class ReadElements {

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // 1. Read the visible text
            WebElement title = driver.findElement(AppiumBy.accessibilityId("login_title"));
            System.out.println("Title text: " + title.getText());

            // 2. Check the element's state
            WebElement login = driver.findElement(AppiumBy.accessibilityId("login_button"));
            System.out.println("Login displayed: " + login.isDisplayed());
            System.out.println("Login enabled: " + login.isEnabled());

            // 3. Read attributes from the element tree
            System.out.println("class: " + login.getAttribute("class"));
            System.out.println("content-desc: " + login.getAttribute("content-desc"));
            System.out.println("clickable: " + login.getAttribute("clickable"));

            // 4. The button's own text is empty: "Login" is in a text element inside it
            System.out.println("Button getText(): [" + login.getText() + "]");
            // findElement on an element searches only inside that element
            WebElement label = login.findElement(
                    AppiumBy.className("android.widget.TextView"));
            System.out.println("Text inside the button: " + label.getText());

            // 5. Where it is on the screen, and how big
            Rectangle r = login.getRect();
            System.out.println("Position: x=" + r.getX() + " y=" + r.getY()
                    + ", size: " + r.getWidth() + " x " + r.getHeight());

            // 6. Tap a toggle and read the text that changes
            WebElement visibility = driver.findElement(
                    AppiumBy.accessibilityId("password_visibility"));
            System.out.println("Before: " + visibility.getText());
            driver.findElement(AppiumBy.accessibilityId("show_password_toggle")).click();
            System.out.println("After tap: " + visibility.getText());

            // 7. A wrong password shows an error message
            driver.findElement(AppiumBy.accessibilityId("username_input"))
                    .sendKeys("qauser");
            driver.findElement(AppiumBy.accessibilityId("password_input"))
                    .sendKeys("wrong");
            driver.hideKeyboard();
            login.click();
            Thread.sleep(1000);
            WebElement error = driver.findElement(AppiumBy.accessibilityId("login_error"));
            System.out.println("Error shown: " + error.getText());
        } finally {
            driver.quit();
        }
    }
}
