package com.qamadeeasy.appium.ch05;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class IosForms {

    static IOSDriver driver;

    /** Finds an element by its accessibility ID, so every step stays short. */
    static WebElement find(String id) {
        return driver.findElement(AppiumBy.accessibilityId(id));
    }

    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                .setWdaLaunchTimeout(Duration.ofMinutes(5));
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // On iOS the button's own label is its text
            WebElement login = find("login_button");
            System.out.println("Login getText(): " + login.getText());
            System.out.println("type: " + login.getAttribute("type"));

            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123\n");
            login.click();
            Thread.sleep(3000);
            find("menu_button").click();
            Thread.sleep(1000);
            find("menu_forms").click();
            Thread.sleep(1000);

            // Type; type again without clearing; clear; type again ("\n" presses Done)
            WebElement name = find("form_text_input");
            WebElement typed = find("typed_text");
            name.sendKeys("Asha");
            System.out.println(typed.getText());
            name.sendKeys("Ravi");
            System.out.println("sendKeys again: " + typed.getText());
            name.clear();
            System.out.println("after clear: " + typed.getText());
            name.sendKeys("Ravi\n");
            System.out.println("typed again: " + typed.getText());

            // A switch: read its "value" and the status text, tap, read both again
            WebElement sw = find("notifications_switch");
            System.out.println("switch value: " + sw.getAttribute("value")
                    + ", status: " + find("notifications_status").getText());
            sw.click();
            Thread.sleep(500);
            System.out.println("after tap: " + sw.getAttribute("value")
                    + ", status: " + find("notifications_status").getText());

            find("city_dropdown").click();
            Thread.sleep(1000);
            find("city_option_Pune").click();
            Thread.sleep(500);
            System.out.println(find("selected_city").getText());
        } finally {
            driver.quit();
        }
    }
}
