package com.qamadeeasy.appium.ch08;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class AndroidAlerts {

    static AndroidDriver driver;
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

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123");
            driver.hideKeyboard();
            tap("login_button");
            tap("menu_button");
            tap("menu_alerts");
            System.out.println("Before: " + result());

            // 1. Simple alert: wait for it, read it, tap OK with accept()
            tap("simple_alert_button");
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("1. Alert text: " + alert.getText());
            alert.accept();
            System.out.println("   After accept(): " + result());

            // 2. Confirm alert: dismiss() taps the cancelling button
            tap("confirm_alert_button");
            alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("2. Alert text: " + alert.getText());
            alert.dismiss();
            System.out.println("   After dismiss(): " + result());

            // 3. The same alert, this time accept() taps "Delete"
            tap("confirm_alert_button");
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            System.out.println("3. After accept(): " + result());

            // 4. An alert is made of ordinary Android elements too
            tap("confirm_alert_button");
            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//*[contains(@resource-id, 'alertTitle')]")));
            System.out.println("4. " + title.getAttribute("resource-id") + ": "
                    + title.getText());
            WebElement cancel = driver.findElement(
                    AppiumBy.xpath("//*[contains(@resource-id, 'button2')]"));
            System.out.println("   " + cancel.getAttribute("resource-id") + ": "
                    + cancel.getText());
            cancel.click();
            System.out.println("   After tapping it: " + result());
        } finally {
            driver.quit();
        }
    }
}
