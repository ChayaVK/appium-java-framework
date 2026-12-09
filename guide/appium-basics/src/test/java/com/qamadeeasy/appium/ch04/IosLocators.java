package com.qamadeeasy.appium.ch04;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class IosLocators {

    public static void main(String[] args) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                .setWdaLaunchTimeout(Duration.ofMinutes(5));
        IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        try {
            // 1. Accessibility ID: the same value as on Android
            WebElement login = driver.findElement(AppiumBy.accessibilityId("login_button"));
            System.out.println("1. accessibilityId  -> " + login.getText());

            // 2. id: on iOS it matches the element's name, so it works here too
            WebElement byId = driver.findElement(AppiumBy.id("login_button"));
            System.out.println("2. id               -> " + byId.getText());

            // 3. Predicate string: conditions on the element's attributes
            WebElement subtitle = driver.findElement(AppiumBy.iOSNsPredicateString(
                    "label == 'Sign in to continue'"));
            System.out.println("3. predicate        -> " + subtitle.getText());

            // 4. Class chain: a fast, XPath-like path for iOS
            WebElement button = driver.findElement(AppiumBy.iOSClassChain(
                    "**/XCUIElementTypeButton[`name == 'login_button'`]"));
            System.out.println("4. class chain      -> " + button.getText());

            // 5. XPath by type and label
            WebElement title = driver.findElement(AppiumBy.xpath(
                    "//XCUIElementTypeStaticText[@label='QAMadeEasy Shop']"));
            System.out.println("5. xpath            -> " + title.getText());

            // 6. Every text box: normal fields and the password (secure) field
            List<WebElement> boxes = driver.findElements(AppiumBy.iOSClassChain(
                    "**/XCUIElementTypeTextField"));
            List<WebElement> secure = driver.findElements(AppiumBy.iOSClassChain(
                    "**/XCUIElementTypeSecureTextField"));
            System.out.println("6. class chain      -> " + boxes.size() + " text box + "
                    + secure.size() + " password box");

            // 7. findElements with no match returns an empty list, not an error
            List<WebElement> none = driver.findElements(
                    AppiumBy.accessibilityId("no_such_element"));
            System.out.println("7. missing element  -> " + none.size() + " found");
        } finally {
            driver.quit();
        }
    }
}
