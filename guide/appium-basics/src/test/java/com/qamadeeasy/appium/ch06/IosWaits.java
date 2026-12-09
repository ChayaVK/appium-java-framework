package com.qamadeeasy.appium.ch06;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class IosWaits {

    static IOSDriver driver;
    static WebDriverWait wait;

    static By id(String id) {
        return AppiumBy.accessibilityId(id);
    }

    static void tap(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(id(id))).click();
    }

    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath());
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("username_input")))
                    .sendKeys("qauser");
            driver.findElement(id("password_input")).sendKeys("Pass@123\n"); // \n = Done
            tap("login_button");
            tap("menu_button");
            tap("menu_forms");

            tap("load_data_button");
            long start = System.currentTimeMillis();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    id("loading_indicator")));
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(id("loaded_message")));
            System.out.printf("%s (after %.1f s)%n", message.getText(),
                    (System.currentTimeMillis() - start) / 1000.0);
        } finally {
            driver.quit();
        }
    }
}
