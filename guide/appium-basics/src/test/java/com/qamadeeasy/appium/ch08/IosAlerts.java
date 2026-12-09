package com.qamadeeasy.appium.ch08;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class IosAlerts {

    static IOSDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    static String result() {
        return driver.findElement(id("alert_result")).getText();
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath());
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123\n");
            tap("login_button");
            tap("menu_button");
            tap("menu_alerts");

            // 1. The same Selenium alert commands as on Android
            tap("simple_alert_button");
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("1. Alert text: " + alert.getText().replace("\n", " | "));
            alert.accept();
            System.out.println("   After accept(): " + result());

            // 2. mobile: alert lists the button labels, then taps one by its label
            tap("confirm_alert_button");
            wait.until(ExpectedConditions.alertIsPresent());
            List<String> buttons = (List<String>) driver.executeScript("mobile: alert",
                    Map.of("action", "getButtons"));
            System.out.println("2. Buttons: " + buttons);
            driver.executeScript("mobile: alert",
                    Map.of("action", "accept", "buttonLabel", "Delete"));
            System.out.println("   After tapping Delete: " + result());

            // 3. On iOS the alert's buttons can be found by their label, like any element
            tap("confirm_alert_button");
            wait.until(ExpectedConditions.elementToBeClickable(id("Cancel"))).click();
            System.out.println("3. After tapping Cancel: " + result());
        } finally {
            driver.quit();
        }
    }
}
