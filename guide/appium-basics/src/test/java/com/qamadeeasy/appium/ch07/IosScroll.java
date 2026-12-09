package com.qamadeeasy.appium.ch07;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class IosScroll {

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
            driver.findElement(id("password_input")).sendKeys("Pass@123\n");
            tap("login_button");
            tap("menu_button");
            tap("menu_long_list");
            wait.until(ExpectedConditions.visibilityOfElementLocated(id("list_item_1")));

            // 1. iOS lists every row, even rows below the bottom of the screen
            WebElement item30 = driver.findElement(id("list_item_30"));
            System.out.println("1. Item 30 found, isDisplayed: " + item30.isDisplayed());

            // 2. mobile: scroll moves the list one screen at a time, in a direction
            String list = ((RemoteWebElement) driver.findElement(id("long_list"))).getId();
            int scrolls = 0;
            while (!item30.isDisplayed() && scrolls < 15) {
                driver.executeScript("mobile: scroll", Map.of("elementId", list,
                        "direction", "down"));
                scrolls++;
            }
            System.out.println("2. After " + scrolls + " scroll(s), isDisplayed: "
                    + item30.isDisplayed() + ", text: " + item30.getText());

            // 3. Keep going until the end of the list is on the screen
            WebElement end = driver.findElement(id("end_of_list"));
            scrolls = 0;
            while (!end.isDisplayed() && scrolls < 15) {
                driver.executeScript("mobile: scroll", Map.of("elementId", list,
                        "direction", "down"));
                scrolls++;
            }
            System.out.println("3. Scrolled " + scrolls + " more time(s), end text: "
                    + end.getText());
        } finally {
            driver.quit();
        }
    }
}
