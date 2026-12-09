package com.qamadeeasy.appium.ch05;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;

public class FormsPlayground {

    static AndroidDriver driver;

    /** Finds an element by its accessibility ID, so every step stays short. */
    static WebElement find(String id) {
        return driver.findElement(AppiumBy.accessibilityId(id));
    }

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // Log in, then open Menu → Forms playground
            find("username_input").sendKeys("qauser");
            find("password_input").sendKeys("Pass@123");
            driver.hideKeyboard();
            find("login_button").click();
            Thread.sleep(3000);
            find("menu_button").click();
            Thread.sleep(1000);
            find("menu_forms").click();
            Thread.sleep(1000);

            // 1. Type; type again without clearing; clear; type again
            WebElement name = find("form_text_input");
            WebElement typed = find("typed_text");
            name.sendKeys("Asha");
            System.out.println("1. " + typed.getText());
            name.sendKeys("Ravi");
            System.out.println("   sendKeys again: " + typed.getText());
            name.clear();
            System.out.println("   after clear: " + typed.getText());
            name.sendKeys("Ravi");
            driver.hideKeyboard();
            System.out.println("   typed again: " + typed.getText());

            // 2. A switch: read "checked", tap it, read it again
            WebElement sw = find("notifications_switch");
            System.out.println("2. switch checked: " + sw.getAttribute("checked"));
            sw.click();
            System.out.println("   after tap: " + sw.getAttribute("checked") + " → "
                    + find("notifications_status").getText());

            // 3. A checkbox
            find("terms_checkbox").click();
            System.out.println("3. " + find("terms_status").getText());

            // 4. A drop-down: tap it, then tap an option in the list that opens
            find("city_dropdown").click();
            Thread.sleep(1000);
            find("city_option_Pune").click();
            Thread.sleep(500);
            System.out.println("4. " + find("selected_city").getText());

            // 5. Submit the form and read the result
            find("submit_form_button").click();
            Thread.sleep(500);
            System.out.println("5. " + find("form_result").getText());
        } finally {
            driver.quit();
        }
    }
}
