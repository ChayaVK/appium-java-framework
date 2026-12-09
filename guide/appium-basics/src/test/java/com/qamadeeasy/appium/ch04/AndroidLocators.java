package com.qamadeeasy.appium.ch04;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.util.List;

public class AndroidLocators {

    public static void main(String[] args) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // 1. Accessibility ID: the first choice
            WebElement login = driver.findElement(AppiumBy.accessibilityId("login_button"));
            System.out.println("1. accessibilityId  -> " + login.getAttribute("class"));

            // 2. resource-id with a UiAutomator selector
            WebElement byResId = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiSelector().resourceId(\"login_button\")"));
            System.out.println("2. resourceId       -> " + byResId.getAttribute("resource-id"));

            // 3. AppiumBy.id looks for com.qamadeeasy.shop:id/login_button
            List<WebElement> byId = driver.findElements(AppiumBy.id("login_button"));
            System.out.println("3. id               -> " + byId.size() + " found");

            // 4. UiAutomator selector by visible text
            WebElement subtitle = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Sign in to continue\")"));
            System.out.println("4. UiSelector text  -> " + subtitle.getText());

            // 5. XPath by class and text
            WebElement title = driver.findElement(AppiumBy.xpath(
                    "//android.widget.TextView[@text='QAMadeEasy Shop']"));
            System.out.println("5. xpath            -> " + title.getText());

            // 6. Class name: every text box on the screen
            List<WebElement> boxes = driver.findElements(
                    AppiumBy.className("android.widget.EditText"));
            System.out.println("6. className        -> " + boxes.size() + " text boxes");

            // 7. findElements with no match returns an empty list, not an error
            List<WebElement> none = driver.findElements(
                    AppiumBy.accessibilityId("no_such_element"));
            System.out.println("7. missing element  -> " + none.size() + " found");
        } finally {
            driver.quit();
        }
    }
}
